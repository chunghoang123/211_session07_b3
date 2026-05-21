package org.example.b3.controller;

import org.example.b3.service.BankingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankingController {

    private final BankingService bankingService;

    public BankingController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    @GetMapping("/withdraw")
    public String withdraw(
            @RequestParam double amount,
            @RequestParam String otp
    ) {

        return bankingService.withdraw(amount, otp);
    }

    @GetMapping("/transfer")
    public String transfer(
            @RequestParam String toUser,
            @RequestParam double amount,
            @RequestParam String otp
    ) {

        return bankingService.transfer(toUser, amount, otp);
    }

    @GetMapping("/balance")
    public String balance() {

        return bankingService.getBalance();
    }
}