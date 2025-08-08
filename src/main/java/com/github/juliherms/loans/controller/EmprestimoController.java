package com.github.juliherms.loans.controller;

import com.github.juliherms.loans.controller.dto.ClienteEmprestimoRequest;
import com.github.juliherms.loans.controller.dto.ClienteEmprestimoResponse;
import com.github.juliherms.loans.service.EmprestimoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmprestimoController {

    private final EmprestimoService loanService;

    public EmprestimoController(EmprestimoService loanService) {
        this.loanService = loanService;
    }

    @PostMapping(value = "/customer-loans")
    public ResponseEntity<ClienteEmprestimoResponse> customerLoans(@RequestBody @Valid ClienteEmprestimoRequest loanRequest) {

        var loanResponse = loanService.checkLoanAvailability(loanRequest);
        return ResponseEntity.ok(loanResponse);
    }
}
