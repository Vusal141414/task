package task.task.service.concrete;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import task.task.dao.entity.TransactionLogEntity;
import task.task.dao.repository.TransactionLogRepository;
import task.task.dto.response.TransactionLogResponse;
import task.task.mapper.TransactionLogMapper;
import task.task.service.abstraction.TransactionLogService;

import java.math.BigDecimal;
import java.util.List;

import static task.task.enums.Action.*;
import static task.task.enums.Status.ACTIVE;
import static task.task.enums.Status.INPROGRESS;

@Service
@Slf4j
@RequiredArgsConstructor
public class TransactionLogImpl implements TransactionLogService {
    TransactionLogRepository transactionLogRepository;

    @Override
    public void logDeposit(Long toAccountId, BigDecimal amount) {

            TransactionLogEntity e = TransactionLogEntity.builder()
                    .status(ACTIVE)
                    .action(DEPOSIT)
                    .amount(amount)
                    .fromAccountId(null)
                    .toAccountId(toAccountId)
                    .build();

            transactionLogRepository.save(e);
            log.debug("Logged DEPOSIT: to={}, amount={}, logId={}",
                    toAccountId, amount, e.getId());
    }

    @Override
    public void logWithdraw(Long fromAccountId, BigDecimal amount) {
        TransactionLogEntity e = TransactionLogEntity.builder()
                .status(ACTIVE)
                .action(WITHDRAW)
                .amount(amount)
                .fromAccountId(fromAccountId)
                .toAccountId(null)
                .build();

        transactionLogRepository.save(e);
        log.debug("Logged WITHDRAW: from={}, amount={}, logId={}",
                fromAccountId, amount, e.getId());
    }

    @Override
    public void logTransfer(Long fromAccountId, Long toAccountId, BigDecimal amount) {
        TransactionLogEntity e = TransactionLogEntity.builder()
                .status(ACTIVE)
                .action(TRANSFER)
                .amount(amount)
                .fromAccountId(fromAccountId)
                .toAccountId(toAccountId)
                .build();

        transactionLogRepository.save(e);
        log.debug("Logged TRANSFER: from={} to={} amount={} logId={}",
                fromAccountId, toAccountId, amount, e.getId());
    }

    @Override
    public List<TransactionLogResponse> listByAccount(Long id) {
        var activeStatuses = List.of(ACTIVE, INPROGRESS);
        return transactionLogRepository.findAllByAccountId(id, activeStatuses)
                .stream()
                .map(TransactionLogMapper.TRANSACTION_LOG_MAPPER::toResponse)
                .toList();
    }
}
