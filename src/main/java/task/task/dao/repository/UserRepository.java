package task.task.dao.repository;

import jakarta.persistence.metamodel.SingularAttribute;
import org.springframework.data.jpa.domain.AbstractPersistable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import task.task.dao.entity.UserEntity;
import task.task.enums.Status;

import java.io.Serializable;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    boolean existsByEmail(String email);

    Optional<UserEntity> findById(@Param("id") Long id,
                                  @Param("statuses") List<Status> statuses);
    List<UserEntity> findAll(@Param("statuses") List<Status> statuses);

    List<UserEntity> id(Long id);
}
