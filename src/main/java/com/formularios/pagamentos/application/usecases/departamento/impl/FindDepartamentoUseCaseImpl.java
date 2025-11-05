package com.formularios.pagamentos.application.usecases.departamento.impl;

import com.formularios.pagamentos.application.entities.Departamento;
import com.formularios.pagamentos.application.gateways.DepartamentoGateway;
import com.formularios.pagamentos.application.usecases.departamento.FindDepartamentoUseCase;

public class FindDepartamentoUseCaseImpl implements FindDepartamentoUseCase {

    private final DepartamentoGateway departamentoGateway;

    public FindDepartamentoUseCaseImpl(DepartamentoGateway departamentoGateway) {
        this.departamentoGateway = departamentoGateway;
    }

    @Override
    public Departamento execute(Long input) {
        return this.departamentoGateway.findById(input);
    }

}
