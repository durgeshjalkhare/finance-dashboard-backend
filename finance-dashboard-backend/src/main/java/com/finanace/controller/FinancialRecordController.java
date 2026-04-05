package com.finanace.controller;
import com.finance.model.FinancialRecord;
import com.finance.service.FinancialRecordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/records")
public class FinancialRecordController {
    private final FinancialRecordService service;

    public FinancialRecordController(FinancialRecordService service) {
        this.service = service;
    }

    @PostMapping
    public FinancialRecord create(@RequestBody FinancialRecord record) {
        return service.create(record);
    }

    @GetMapping
    public List<FinancialRecord> getAll() {
        return service.getAll();
    }

    @GetMapping("/type")
    public List<FinancialRecord> getByType(@RequestParam String type) {
        return service.getByType(type);
    }

    @GetMapping("/category")
    public List<FinancialRecord> getByCategory(@RequestParam String category) {
        return service.getByCategory(category);
    }
}
