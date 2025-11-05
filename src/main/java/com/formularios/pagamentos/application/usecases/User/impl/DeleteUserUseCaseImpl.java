package com.formularios.pagamentos.application.usecases.User.impl;

import com.formularios.pagamentos.application.gateways.UserGateway;
import com.formularios.pagamentos.application.usecases.User.DeleteUserUseCase;

public class DeleteUserUseCaseImpl implements DeleteUserUseCase {

    private final UserGateway userGateway;

    public DeleteUserUseCaseImpl(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    @Override
    public Void execute(Long input) {
        this.userGateway.delete(input);
        return null;
    }

}
