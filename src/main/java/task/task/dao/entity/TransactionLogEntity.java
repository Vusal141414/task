package task.task.dao.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import task.task.enums.Action;
import task.task.enums.Status;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static jakarta.persistence.GenerationType.IDENTITY;
import static lombok.AccessLevel.PRIVATE;

@Data
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "transactions_logs")
@FieldDefaults(level = PRIVATE)
public class TransactionLogEntity {
    @Id
    @GeneratedValue(strategy = IDENTITY)
    Long id;

    @Enumerated(EnumType.STRING)
    Status status;
    @Enumerated(EnumType.STRING)
    Action action;

    BigDecimal amount;

    Long fromAccountId;
    Long toAccountId;

    @CreationTimestamp
    LocalDateTime created;


}
