package com.finanace.service;
import com.finance.model.FinancialRecord;
import com.finance.repository.FinancialRecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FinancialRecordService {
    private final FinancialRecordRepository repo;

    public FinancialRecordService(FinancialRecordRepository repo) {
        this.repo = repo;
    }

    public FinancialRecord create(FinancialRecord record) {
        if (record.getAmount() <= 0) {
            throw new RuntimeException("Amount must be positive");
        }
        return repo.save(record);
    }

    public List<FinancialRecord> getAll() {
        return repo.findAll();
    }

    public List<FinancialRecord> getByType(String type) {
        return repo.findByType(type);
    }

    public List<FinancialRecord> getByCategory(String category) {
        return repo.findByCategory(category);
    }
}
