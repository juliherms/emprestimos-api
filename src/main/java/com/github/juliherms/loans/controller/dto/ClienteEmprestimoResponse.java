package com.github.juliherms.loans.controller.dto;

import java.util.List;

public record ClienteEmprestimoResponse(String customer, List<EmprestimoResponse> loans) {
}
