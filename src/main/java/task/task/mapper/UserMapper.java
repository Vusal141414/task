package task.task.mapper;

import task.task.dao.entity.UserEntity;
import task.task.dto.request.CreateUserRequest;
import task.task.dto.request.UpdateUserRequest;
import task.task.dto.response.UserResponse;
import task.task.enums.Status;

import java.time.LocalDateTime;

import static task.task.enums.Status.ACTIVE;

public enum UserMapper {
    USER_MAPPER;

    public UserEntity toEntityCreate(CreateUserRequest request) {
        return UserEntity.builder()
                .status(ACTIVE)
                .fullName(request.getFullName())
                .age(request.getAge())
                .email(request.getEmail())
                .build();
    }

    public void updateEntity(UserEntity entity, UpdateUserRequest request) {

        entity.setStatus(Status.INPROGRESS);

        if (request.getFullName() != null) {
            entity.setFullName(request.getFullName());
        }
        if (request.getAge() != null) {
            entity.setAge(request.getAge());
        }
        if (request.getEmail() != null) {
            entity.setEmail(request.getEmail());
        }
    }

    public UserResponse toResponse(UserEntity entity) {
        return UserResponse.builder()
                .id(entity.getId())
                .status(entity.getStatus())
                .fullname(entity.getFullName())
                .age(entity.getAge())
                .email(entity.getEmail())
                .created(LocalDateTime.from(entity.getCreated()))
                .updated(entity.getUpdated())
                .build();
    }
}
