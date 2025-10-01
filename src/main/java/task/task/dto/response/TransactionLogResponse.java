package task.task.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;
import task.task.enums.Action;
import task.task.enums.Currency;
import task.task.enums.Status;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static lombok.AccessLevel.PRIVATE;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level=PRIVATE)
public class TransactionLogResponse {
    Long id;
    Status status;
    Action action;
    Currency currency;
    BigDecimal amount;
    Long fromAccountId;
    Long toAccountId;
    LocalDateTime createdAt;
}
