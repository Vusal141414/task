package task.task.service.abstraction;

import jakarta.persistence.metamodel.SingularAttribute;
import jakarta.transaction.Transactional;
import org.apache.coyote.BadRequestException;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.data.jpa.domain.AbstractPersistable;
import task.task.dto.request.CreateAccountRequest;
import task.task.dto.request.DepositRequest;
import task.task.dto.request.TransferRequest;
import task.task.dto.request.WithdrawRequest;
import task.task.dto.response.AccountResponse;

import java.io.Serializable;
import java.util.List;

public interface AccountService {
    AccountResponse create(CreateAccountRequest request);

    void transfer(TransferRequest request) throws BadRequestException, ChangeSetPersister.NotFoundException;

    @Transactional
    void deposit(DepositRequest request) throws BadRequestException;

    @Transactional
    void withdraw(WithdrawRequest request) throws BadRequestException;

    List<AccountResponse> getAll();
    void delete(SingularAttribute<AbstractPersistable, Serializable> id);

}
