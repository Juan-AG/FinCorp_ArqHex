package com.fincorp.application.port.in;
import com.fincorp.domain.model.Credit;
import java.util.List;

public interface CreditUseCase {
    Credit create(String employeeName, double salary, double amount);
    List<Credit> getAll();
    Credit update(Long id, String employeeName, double salary, double amount);
    void delete(Long id);
}
