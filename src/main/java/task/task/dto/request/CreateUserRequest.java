package task.task.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import static lombok.AccessLevel.PRIVATE;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = PRIVATE)
public class CreateUserRequest {
    @NotBlank(message = "Name can not be blank")
    @Size(max = 60)
    String fullName;
    @NotBlank(message="Email bos ola bilmez")
    @Email(message = "Email formati yanlisdir")
    String email;
    @NotNull(message = "Yas bos ola bilmez")
    @Min(value = 18, message = "Age must be at least 18")
    @Max(value = 100, message = "Age must be less than or equal to 100")
    Integer age;
}
