package com.fincorp.infrastructure.controller;

import com.fincorp.application.port.in.CreditUseCase;
import com.fincorp.domain.model.Credit;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/credits")
public class CreditController {

    private final CreditUseCase useCase;

    public CreditController(CreditUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    public Credit create(@RequestBody Map<String, Object> body) {
        String employeeName = (String) body.get("employeeName");
        double salary = ((Number) body.get("salary")).doubleValue();
        double amount = ((Number) body.get("amount")).doubleValue();
        return useCase.create(employeeName, salary, amount);
    }

    @GetMapping
    public List<Credit> getAll() {
        return useCase.getAll();
    }

    @PutMapping("/{id}")
    public Credit update(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        String employeeName = (String) body.get("employeeName");
        double salary = ((Number) body.get("salary")).doubleValue();
        double amount = ((Number) body.get("amount")).doubleValue();
        return useCase.update(id, employeeName, salary, amount);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        useCase.delete(id);
    }
}
