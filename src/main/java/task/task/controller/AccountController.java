package task.task.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import task.task.dto.request.CreateAccountRequest;
import task.task.dto.request.DepositRequest;
import task.task.dto.request.TransferRequest;
import task.task.dto.request.WithdrawRequest;
import task.task.dto.response.AccountResponse;
import task.task.service.abstraction.AccountService;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@Slf4j
@RestController
@RequestMapping("/v1/accounts")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AccountController {
    AccountService accountService;
    @Operation(summary = "createAccount")
    @PostMapping
    @ResponseStatus(CREATED)
    public AccountResponse create(@Valid @RequestBody CreateAccountRequest request) {
        log.info("REST: create account for userId={}", request.getUserId());
        return accountService.create(request);
    }

    @Operation(summary = "depositToAccount")
    @PostMapping("/{id}/deposit")
    @ResponseStatus(NO_CONTENT)
    public void deposit(@PathVariable Long id,
                        @Valid @RequestBody DepositRequest request) throws BadRequestException {
        log.info("REST: deposit into accountId={} amount={}", id, request.getAmount());
        accountService.deposit(request);
    }

    @Operation(summary = "withdrawFromAccount")
    @PostMapping("/{id}/withdraw")
    @ResponseStatus(NO_CONTENT)
    public void withdraw(@PathVariable Long id,
                         @Valid @RequestBody WithdrawRequest request) throws BadRequestException {
        log.info("REST: withdraw from accountId={} amount={}", id, request.getAmount());
        accountService.withdraw(request);
    }

    @Operation(summary = "transferBetweenAccounts")
    @PostMapping("/transfer")
    @ResponseStatus(NO_CONTENT)
    public void transfer(@Valid @RequestBody TransferRequest request) throws BadRequestException, ChangeSetPersister.NotFoundException {
        log.info("REST: transfer from={} to={} amount={}",
                request.getFromAccountId(), request.getToAccountId(), request.getAmount());
        accountService.transfer(request);
    }

    @Operation(summary = "getAllAccounts", description = "Bütün account-ları qaytarır")
    @GetMapping
    @ResponseStatus(NO_CONTENT)
    public List<AccountResponse> getAll() {
        log.info("REST: get all accounts");
        return accountService.getAll();
    }

    @Operation(summary = "deleteAccount", description = "Account-u silir (soft delete)")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        log.info("REST: delete account {}", id);
        accountService.delete(id);
    }
}