package task.task.dto.request;

import jakarta.validation.constraints.Email;
import lombok.*;
import lombok.experimental.FieldDefaults;

import static lombok.AccessLevel.PRIVATE;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = PRIVATE)
public class UpdateUserRequest {
    String fullName;

    Integer age;

    @Email(message = "E-poçt etibarlı olmalıdır")
    String email;
}
