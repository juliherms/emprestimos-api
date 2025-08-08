package com.github.juliherms.loans.controller.dto;

import com.github.juliherms.loans.domain.Cliente;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.br.CPF;

public record ClienteEmprestimoRequest(@Min(value = 18) @NotNull Integer age,
                                       @CPF String cpf,
                                       @NotBlank String name,
                                       @Min(value = 1000) Double income,
                                       @NotBlank  String location) {

    public Cliente toCliente() {
        return new Cliente(
                age,
                cpf,
                name,
                income,
                location
        );
    }
}
