package com.formularios.pagamentos.application.usecases.User.impl;

import com.formularios.pagamentos.application.entities.User;
import com.formularios.pagamentos.application.gateways.UserGateway;
import com.formularios.pagamentos.application.usecases.User.CreateUserUseCase;

public class CreateUserUseCaseImpl implements CreateUserUseCase {

    private final UserGateway userGateway;

    public CreateUserUseCaseImpl(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    @Override
    public User execute(User input) {
        return this.userGateway.create(input);
    }

}
