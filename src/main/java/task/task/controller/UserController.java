package task.task.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;
import task.task.dto.request.CreateUserRequest;
import task.task.dto.request.UpdateUserRequest;
import task.task.dto.response.UserResponse;
import task.task.service.abstraction.UserService;

import static lombok.AccessLevel.PRIVATE;
import static org.springframework.http.HttpStatus.*;

@RestController
@RequestMapping("v1/users")
@RequiredArgsConstructor
@FieldDefaults(level = PRIVATE, makeFinal = true)
public class UserController {
    UserService userService;

    @PostMapping("/create")
    @ResponseStatus(CREATED)
    public UserResponse create(@Valid @RequestBody CreateUserRequest request) {
        return userService.create(request);
    }

    @DeleteMapping("delete/{id}")
    @ResponseStatus(NO_CONTENT)
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }

    @PutMapping("update/{id}")
    @ResponseStatus(OK)
    public UserResponse updateUserById(@PathVariable Long id, @Valid @RequestBody UpdateUserRequest request) {
        return userService.update(request);
    }

    @GetMapping("find/{id}")
    @ResponseStatus(OK)
    public UserResponse findById(@PathVariable Long id) {
        return userService.getById(id);
    }

}
