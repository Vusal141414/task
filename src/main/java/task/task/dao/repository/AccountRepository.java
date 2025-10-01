package task.task.dao.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import task.task.dao.entity.AccountEntity;
import task.task.enums.Status;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<AccountEntity, Long> {
    Optional<AccountEntity> findById(Long id, List<Status> active);
    List<AccountEntity> findAll(List<Status> statuses);
}
