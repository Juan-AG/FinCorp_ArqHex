package com.fincorp.application.port.out;
import com.fincorp.domain.model.Credit;
import java.util.List;

public interface CreditRepository {
    Credit save(Credit credit);
    List<Credit> findAll();
    void deleteById(Long id);
}
