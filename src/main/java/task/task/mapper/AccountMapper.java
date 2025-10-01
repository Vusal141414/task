package task.task.mapper;

import task.task.dao.entity.AccountEntity;
import task.task.dto.request.CreateAccountRequest;
import task.task.dto.response.AccountResponse;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static task.task.enums.Status.ACTIVE;

public enum AccountMapper {
    ACCOUNT_MAPPER;
    public AccountEntity toEntity(CreateAccountRequest request) {
        return AccountEntity.builder()
                .userId(request.getUserId())
                .balance(BigDecimal.ZERO)
                .status(ACTIVE)
                .build();
    }
    public AccountResponse toResponse(AccountEntity entity) {
        return AccountResponse.builder()
                .id(entity.getId())
                .status(entity.getStatus())
                .balance(entity.getBalance())
                .userId(entity.getUserId())
                .created(LocalDateTime.from(entity.getCreated()))
                .updated(entity.getUpdated())
                .build();
    }

}
