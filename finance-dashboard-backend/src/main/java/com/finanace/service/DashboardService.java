package com.finanace.service;

import com.finance.model.FinancialRecord;
import com.finance.repository.FinancialRecordRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {
    private final FinancialRecordRepository repo;

    public DashboardService(FinancialRecordRepository repo) {
        this.repo = repo;
    }

    public double income() {
        return repo.findAll().stream()
                .filter(r -> r.getType().equalsIgnoreCase("INCOME"))
                .mapToDouble(FinancialRecord::getAmount)
                .sum();
    }

    public double expense() {
        return repo.findAll().stream()
                .filter(r -> r.getType().equalsIgnoreCase("EXPENSE"))
                .mapToDouble(FinancialRecord::getAmount)
                .sum();
    }

    public double balance() {
        return income() - expense();
    }
}
