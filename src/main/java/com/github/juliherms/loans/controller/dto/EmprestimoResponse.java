package com.github.juliherms.loans.controller.dto;

import com.github.juliherms.loans.domain.TipoEmprestimo;

public record EmprestimoResponse(TipoEmprestimo loanType, Double interestRate) {
}
