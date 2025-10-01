package task.task.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;
import task.task.enums.Status;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static lombok.AccessLevel.PRIVATE;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level=PRIVATE)
public class AccountResponse {
    Long id;
    Status status;
    BigDecimal balance;
    Long userId;
    LocalDateTime created;
    LocalDateTime updated;
}
