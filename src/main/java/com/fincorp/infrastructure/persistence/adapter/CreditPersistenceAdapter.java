package com.fincorp.infrastructure.persistence.adapter;

import com.fincorp.application.port.out.CreditRepository;
import com.fincorp.domain.model.Credit;
import com.fincorp.infrastructure.persistence.entity.CreditEntity;
import com.fincorp.infrastructure.persistence.repository.SpringDataCreditRepository;
import java.util.List;
import java.util.stream.Collectors;

public class CreditPersistenceAdapter implements CreditRepository {

    private final SpringDataCreditRepository repo;

    public CreditPersistenceAdapter(SpringDataCreditRepository repo) {
        this.repo = repo;
    }

    public Credit save(Credit credit) {
        CreditEntity entity = new CreditEntity();
        entity.id = credit.getId();
        entity.employeeName = credit.getEmployeeName();
        entity.salary = credit.getSalary();
        entity.amount = credit.getAmount();
        entity.status = credit.getStatus();
        CreditEntity saved = repo.save(entity);
        return new Credit(saved.id, saved.employeeName, saved.salary, saved.amount, saved.status);
    }

    public List<Credit> findAll() {
        return repo.findAll().stream()
                .map(e -> new Credit(e.id, e.employeeName, e.salary, e.amount, e.status))
                .collect(Collectors.toList());
    }

    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
