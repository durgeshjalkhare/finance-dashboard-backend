package com.finanace.controller;
import com.finance.service.DashboardService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {
    private final DashboardService service;

    public DashboardController(DashboardService service) {
        this.service = service;
    }

    @GetMapping("/income")
    public double income() {
        return service.income();
    }

    @GetMapping("/expense")
    public double expense() {
        return service.expense();
    }

    @GetMapping("/balance")
    public double balance() {
        return service.balance();
    }
}
