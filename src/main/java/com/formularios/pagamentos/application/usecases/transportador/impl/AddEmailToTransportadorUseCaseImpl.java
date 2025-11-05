package com.formularios.pagamentos.application.usecases.transportador.impl;

import com.formularios.pagamentos.application.entities.Email;
import com.formularios.pagamentos.application.gateways.TransportadorGateway;
import com.formularios.pagamentos.application.usecases.transportador.AddEmailToTransportadorUseCase;

public class AddEmailToTransportadorUseCaseImpl implements AddEmailToTransportadorUseCase {

    private final TransportadorGateway transportadorGateway;

    public AddEmailToTransportadorUseCaseImpl(TransportadorGateway transportadorGateway) {
        this.transportadorGateway = transportadorGateway;
    }

    @Override
    public Void execute(Email email, long id) {
        return transportadorGateway.createEmail(id, email);
    }

}
