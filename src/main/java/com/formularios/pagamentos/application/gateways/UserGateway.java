package com.formularios.pagamentos.application.gateways;

import com.formularios.pagamentos.application.entities.User;

public interface UserGateway extends Gateway<User> {

    User findByMatricula(String matricula);

}
