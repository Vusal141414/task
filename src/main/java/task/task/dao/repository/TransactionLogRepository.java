package task.task.dao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import task.task.dao.entity.TransactionLogEntity;
import task.task.enums.Status;

import java.util.List;

public interface TransactionLogRepository extends JpaRepository<TransactionLogEntity, Long> {
    List<TransactionLogEntity> findAllByAccountId(@Param("accountId") Long accountId,
                                                  @Param("statuses") List<Status> statuses);
}
