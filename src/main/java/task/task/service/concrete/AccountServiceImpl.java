package task.task.service.concrete;

import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.data.jpa.domain.AbstractPersistable;
import org.springframework.stereotype.Service;
import task.task.dao.entity.AccountEntity;
import task.task.dao.repository.AccountRepository;
import task.task.dto.request.CreateAccountRequest;
import task.task.dto.request.DepositRequest;
import task.task.dto.request.TransferRequest;
import task.task.dto.request.WithdrawRequest;
import task.task.dto.response.AccountResponse;
import task.task.exception.NotFoundException;
import task.task.mapper.AccountMapper;
import task.task.service.abstraction.AccountService;
import task.task.service.abstraction.TransactionLogService;
import task.task.service.abstraction.UserService;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;
import static task.task.enums.Status.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    UserService userService;

    TransactionLogService transactionLogService;

    AccountRepository accountRepository;
    @Override
    @Transactional
    public AccountResponse create(CreateAccountRequest request) {
        log.info("Create account for userId= {}", request.getUserId());
        userService.getById(request.getUserId());

        AccountEntity entity = AccountMapper.ACCOUNT_MAPPER.toEntity(request);

        AccountEntity saved =  accountRepository.save(entity);

        log.info("Account created: id={} userId={}", saved.getId(), saved.getUserId());

        return AccountMapper.ACCOUNT_MAPPER.toResponse(saved);
    }

    @Override
    @Transactional
    public void transfer(TransferRequest request) throws BadRequestException, ChangeSetPersister.NotFoundException {
        log.info("Transfer started: from ={}, to={}, amount={}",
                request.getFromAccountId(), request.getToAccountId(),
                request.getAmount());

        if(request.getFromAccountId() == null || request.getToAccountId() == null) {
            throw new BadRequestException("Both fromAccountId and toAccountId are required");
        }

        if(request.getFromAccountId().equals(request.getToAccountId())) {
            throw new BadRequestException("Transfer between same accounts is not allowed");
        }

        if(request.getAmount() ==null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException("Amount must be greater than 0");
        }

        var active = List.of(ACTIVE, INPROGRESS);

        AccountEntity from = accountRepository.findById(request.getFromAccountId(), active)
                .orElseThrow(() -> new NotFoundException("Account not found" + request.getFromAccountId()));

        AccountEntity to = accountRepository.findById(request.getToAccountId(), active)
                .orElseThrow(() -> new ChangeSetPersister.NotFoundException());

        if(from.getBalance().compareTo(request.getAmount()) < 0) {
            throw new BadRequestException("Insufficient balance");
        }

        from.setBalance(from.getBalance().subtract(request.getAmount()));
        to.setBalance(to.getBalance().add(request.getAmount()));

        accountRepository.save(from);
        accountRepository.save(to);

        transactionLogService.logTransfer(
                from.getId(),
                to.getId(),
                request.getAmount()
        );

        log.info("Transfer finished: from={} to={} amount={}",
                from.getId(), to.getId(), request.getAmount());

    }
    @Override
    @Transactional
    public void deposit(DepositRequest request) throws BadRequestException {
        log.info("Deposit started: accountId={}, amount={}",
                id, request.getAmount());
        var active = List.of(ACTIVE, INPROGRESS,DELETED);


        AccountEntity account = accountRepository.findById(id, active)
                .orElseThrow(() -> new NotFoundException("Account not found" + id));

        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException("Amount must be greater than 0");
        }

        BigDecimal newBalance = account.getBalance().add(request.getAmount());
        account.setBalance(newBalance);
        accountRepository.save(account);

        transactionLogService.logDeposit(
                account.getId(),
                request.getAmount()
        );
        log.info("Deposit finished: accountId={}, amount={}, newBalance={}",
                account.getId(), request.getAmount(), account.getBalance());

    }

    @Transactional
    @Override
    public void withdraw(WithdrawRequest request) throws BadRequestException {
        log.info("Withdraw started: accountId={}, amount={}", id, request.getAmount());

        var active = List.of(ACTIVE, INPROGRESS);

        AccountEntity account = accountRepository.findById(id, active)
                .orElseThrow(() -> new NotFoundException("Account not found" + id));

        if(request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BadRequestException("Amount must be greater than 0");
        }

        if(account.getBalance().compareTo(request.getAmount()) < 0) {
            throw new BadRequestException("Amount must be less than 0");
        }

        BigDecimal newBalance = account.getBalance().subtract(request.getAmount());

        account.setBalance(newBalance);

        accountRepository.save(account);

        transactionLogService.logWithdraw(
                account.getId(),
                request.getAmount()
        );

        log.info("Withdraw finished: accountId={}, amount={}, newBalance={}",
                account.getId(), request.getAmount(), newBalance);
    }


    @Override
    public List<AccountResponse> getAll() {
        log.info("Fetching all accounts");

        var active = List.of(ACTIVE, INPROGRESS);

        List<AccountEntity> entities = accountRepository.findAll(active);

        List<AccountResponse> responses = entities.stream()
                .map(AccountMapper.ACCOUNT_MAPPER::toResponse)
                .collect(Collectors.toList());

        log.info("Fetched {} accounts: ", responses.size());

        return responses;
    }

    @Override
    public void delete(SingularAttribute<AbstractPersistable, Serializable> id) {
        log.info("Soft delete started: accountId={}", id);

        var active = List.of(ACTIVE, INPROGRESS);
        AccountEntity account = accountRepository.findById(id, active)
                .orElseThrow(() -> new NotFoundException("Account not found: " + id));

        account.setStatus(DELETED);
        accountRepository.save(account);

        log.info("Soft delete finished: accountId={} (status=DELETED)", id);
    }
}


