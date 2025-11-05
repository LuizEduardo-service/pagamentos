package com.formularios.pagamentos.application.usecases.departamento.impl;

import com.formularios.pagamentos.application.entities.Departamento;
import com.formularios.pagamentos.application.gateways.DepartamentoGateway;
import com.formularios.pagamentos.application.usecases.departamento.CreateDepartamentoUseCase;

public class CreateDepartamentoUseCaseImpl implements CreateDepartamentoUseCase {

    private final DepartamentoGateway departamentoGateway;

    public CreateDepartamentoUseCaseImpl(DepartamentoGateway departamentoGateway) {
        this.departamentoGateway = departamentoGateway;
    }

    @Override
    public Departamento execute(Departamento input) {
        return this.departamentoGateway.create(input);
    }

}
