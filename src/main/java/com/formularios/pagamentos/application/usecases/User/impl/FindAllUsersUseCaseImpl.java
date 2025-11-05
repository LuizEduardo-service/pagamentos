package com.formularios.pagamentos.application.usecases.User.impl;

import java.util.List;

import com.formularios.pagamentos.application.entities.User;
import com.formularios.pagamentos.application.gateways.UserGateway;
import com.formularios.pagamentos.application.usecases.User.FindAllUsersUseCase;

public class FindAllUsersUseCaseImpl implements FindAllUsersUseCase {

    private final UserGateway userGateway;

    public FindAllUsersUseCaseImpl(UserGateway userGateway) {
        this.userGateway = userGateway;
    }

    @Override
    public List<User> execute(Void input) {
        return this.userGateway.findAll();
    }

}
