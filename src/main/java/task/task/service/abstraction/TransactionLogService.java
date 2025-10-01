package task.task.service.abstraction;

import task.task.dto.response.TransactionLogResponse;

import java.math.BigDecimal;
import java.util.List;

public interface TransactionLogService {
    void logDeposit(Long toAccountId,
                    BigDecimal amount);

    void logWithdraw(Long fromAccountId,
                     BigDecimal amount);

    void logTransfer(Long fromAccountId,
                     Long toAccountId,
                     BigDecimal amount);
    List<TransactionLogResponse> listByAccount(Long id);
}
