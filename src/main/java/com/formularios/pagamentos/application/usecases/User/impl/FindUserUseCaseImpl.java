package com.formularios.pagamentos.application.usecases.User.impl;

import com.formularios.pagamentos.application.entities.User;
import com.formularios.pagamentos.application.gateways.UserGateway;
import com.formularios.pagamentos.application.usecases.User.FindUserUseCase;

public class FindUserUseCaseImpl implements FindUserUseCase {

    private final UserGateway userGateway;

    public FindUserUseCaseImpl(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    @Override
    public User execute(Long input) {
        return this.userGateway.findById(input);
    }

}
