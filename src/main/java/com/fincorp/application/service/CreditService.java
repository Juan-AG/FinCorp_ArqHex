package com.fincorp.application.service;

import com.fincorp.application.port.in.CreditUseCase;
import com.fincorp.application.port.out.CreditRepository;
import com.fincorp.domain.model.Credit;
import com.fincorp.domain.service.CreditApprovalService;
import java.util.List;

public class CreditService implements CreditUseCase {

    private final CreditRepository repo;
    private final CreditApprovalService approval = new CreditApprovalService();

    public CreditService(CreditRepository repo) {
        this.repo = repo;
    }

    public Credit create(String employeeName, double salary, double amount) {
        String status = approval.evaluate(salary, amount);
        return repo.save(new Credit(null, employeeName, salary, amount, status));
    }

    public List<Credit> getAll() {
        return repo.findAll();
    }

    public Credit update(Long id, String employeeName, double salary, double amount) {
        String status = approval.evaluate(salary, amount);
        return repo.save(new Credit(id, employeeName, salary, amount, status));
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
