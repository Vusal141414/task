package task.task.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;
import task.task.enums.Status;

import java.time.LocalDateTime;

import static lombok.AccessLevel.PRIVATE;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level =PRIVATE)
public class UserResponse {
    Long id;
    Status status;
    String fullname;
    Integer age;
    String email;
    LocalDateTime created;
    LocalDateTime updated;
}
