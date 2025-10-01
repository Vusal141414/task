package task.task.service.abstraction;

import task.task.dto.request.CreateUserRequest;
import task.task.dto.request.UpdateUserRequest;
import task.task.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse create(CreateUserRequest request);
    UserResponse update(UpdateUserRequest request);
    void delete(Long id);
    UserResponse getById(Long id);
    List<UserResponse> findAll();
}
