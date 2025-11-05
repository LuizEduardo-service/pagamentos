package com.formularios.pagamentos.application.usecases.User.impl;

import com.formularios.pagamentos.application.entities.User;
import com.formularios.pagamentos.application.gateways.UserGateway;
import com.formularios.pagamentos.application.usecases.User.FindUserByMatriculaUseCase;

public class FindUserByMatriculaUseCaseImpl implements FindUserByMatriculaUseCase {

    private final UserGateway userGateway;

    public FindUserByMatriculaUseCaseImpl(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    @Override
    public User execute(String input) {
        return userGateway.findByMatricula(input);
    }

}
