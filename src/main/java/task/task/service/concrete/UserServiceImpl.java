package task.task.service.concrete;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;
import task.task.dao.entity.UserEntity;
import task.task.dao.repository.UserRepository;
import task.task.dto.request.CreateUserRequest;
import task.task.dto.request.UpdateUserRequest;
import task.task.dto.response.UserResponse;
import task.task.service.abstraction.UserService;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;
import static task.task.enums.Status.*;

@Service
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserServiceImpl implements UserService {
    UserRepository userRepository;

    @Override
    public UserResponse create(CreateUserRequest request) {
        log.info("Creating user with email= {} and fullName= {}",
                request.getEmail(),  request.getFullName());

        if (userRepository.existsByEmail(request.getEmail())) {
            log.warn("User creation failed: email {} already exists", request.getEmail());
            throw new BadRequestException("Email already exists: " + request.getEmail());
        }

        UserEntity entity = UserMapper.USER_MAPPER.toEntityCreate(request);

        UserEntity saved = userRepository.save(entity);

        log.info("User created successfully with id= {}", saved.getId());

        return UserMapper.USER_MAPPER.toResponse(saved);
    }

    @Override
    public UserResponse update(Long id, UpdateUserRequest request) {
        log.info("Updating user with id= {}", id);

        UserEntity entity = userRepository.findById(id)
                .orElseThrow(() -> new ChangeSetPersister.NotFoundException("User not found"));

        UserMapper.USER_MAPPER.updateEntity(entity,  request);

        UserEntity saved = userRepository.save(entity);

        log.info("User updated successfully with id= {}", saved.getId());


        return UserMapper.USER_MAPPER.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        log.info("Deleting user with id= {}", id);

        UserEntity entity = userRepository.findById(id)
                .orElseThrow(() -> new ChangeSetPersister.NotFoundException("User not found"));

        entity.setStatus(DELETED);

        userRepository.save(entity);

        log.info("User deleted successfully with id= {}", id);
    }

    @Override
    public UserResponse getById(Long id) {
        log.info("Fetching user by id={}", id);

        var active = List.of(ACTIVE, INPROGRESS);

        UserEntity entity = userRepository.findById(id, active)
                .orElseThrow(() -> new NotFoundException("User not found: " + id));

        UserResponse resp = UserMapper.USER_MAPPER.toResponse(entity);

        log.info("Fetched user id={} (status={})", resp.getId(), resp.getStatus());

        return resp;
    }

    @Override
    public List<UserResponse> findAll() {
        log.info("Fetching all users");

        var active = List.of(ACTIVE, INPROGRESS);

        List<UserResponse> list = userRepository.findAll(active)
                .stream()
                .map(UserMapper.USER_MAPPER::toResponse)
                .toList();

        log.info("Fetched {} users", list.size());

        return list;
    }
}
