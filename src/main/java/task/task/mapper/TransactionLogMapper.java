package task.task.mapper;

import task.task.dao.entity.TransactionLogEntity;
import task.task.dto.response.TransactionLogResponse;

import java.time.LocalDateTime;

public enum TransactionLogMapper {
    TRANSACTION_LOG_MAPPER;

    public TransactionLogResponse toResponse(TransactionLogEntity entity) {
        return TransactionLogResponse.builder()
                .id(entity.getId())
                .status(entity.getStatus())
                .action(entity.getAction())
                .amount(entity.getAmount())
                .fromAccountId(entity.getFromAccountId())
                .toAccountId(entity.getToAccountId())
                .createdAt(LocalDateTime.from(entity.getCreated()))
                .build();


    }

}
