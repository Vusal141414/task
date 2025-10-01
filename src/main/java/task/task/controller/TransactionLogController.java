package task.task.controller;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;
import task.task.dto.response.TransactionLogResponse;
import task.task.service.abstraction.TransactionLogService;
import task.task.service.concrete.TransactionLogImpl;

import java.util.List;

import static lombok.AccessLevel.PRIVATE;
import static org.springframework.http.HttpStatus.OK;

@RestController
@RequestMapping("v1/transactions")
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = PRIVATE)
public class TransactionLogController {
    TransactionLogImpl tranLogService;
    private final TransactionLogService transactionLogService;

    @GetMapping("find/{accountId}")
    @ResponseStatus(OK)
    public List<TransactionLogResponse> findTransactionByAccountId(@PathVariable Long accountId) {
        return transactionLogService.listByAccount(accountId);
    }
}
