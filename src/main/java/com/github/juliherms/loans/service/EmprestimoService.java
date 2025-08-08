package com.github.juliherms.loans.service;

import com.github.juliherms.loans.controller.dto.ClienteEmprestimoRequest;
import com.github.juliherms.loans.controller.dto.ClienteEmprestimoResponse;
import com.github.juliherms.loans.controller.dto.EmprestimoResponse;
import com.github.juliherms.loans.domain.Emprestimo;
import com.github.juliherms.loans.domain.TipoEmprestimo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmprestimoService {

    public ClienteEmprestimoResponse checkLoanAvailability(ClienteEmprestimoRequest loanRequest) {

        var customer = loanRequest.toCliente();
        var loan = new Emprestimo(customer);

        // define a listagem de empréstimos
        List<EmprestimoResponse> loans = new ArrayList<>();

        if(loan.isPersonalLoanAvailable()) {
            //adiciona o emprestimo pessoal
            loans.add(new EmprestimoResponse(TipoEmprestimo.PERSONAL, loan.getPersonalLoanInterestRate()));
        }

        if(loan.isConsigmentLoanAvailable()){
            //adiciona o emprestimo consignado
            loans.add(new EmprestimoResponse(TipoEmprestimo.CONSIGNMENT,loan.getConsigmentLoanInterestRate()));
        }

        if(loan.isGuaranteedLoanAvailable()) {
            //adiciona o emprestimo com garantia
            loans.add(new EmprestimoResponse(TipoEmprestimo.GUARANTEED, loan.getGuaranteedLoanInterestRate()));
        }

        return new ClienteEmprestimoResponse(loanRequest.name(),loans);
    }
}
