package com.formularios.pagamentos.application.usecases.transportador.impl;

import com.formularios.pagamentos.application.entities.Transportador;
import com.formularios.pagamentos.application.gateways.TransportadorGateway;
import com.formularios.pagamentos.application.usecases.transportador.CreateTransportadorUseCase;

public class CreateTransportadorUseCaseImpl implements CreateTransportadorUseCase {

    private final TransportadorGateway transportadorGateway;

    public CreateTransportadorUseCaseImpl(TransportadorGateway transportadorGateway) {
        this.transportadorGateway = transportadorGateway;
    }

    @Override
    public Transportador execute(Transportador input) {
        return transportadorGateway.create(input);
    }

}
