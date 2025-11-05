package com.formularios.pagamentos.application.usecases.transportador.impl;

import com.formularios.pagamentos.application.entities.Transportador;
import com.formularios.pagamentos.application.gateways.TransportadorGateway;
import com.formularios.pagamentos.application.usecases.transportador.UpdateTransportadorUseCase;

public class UpdateTransportadorUseCaseImpl implements UpdateTransportadorUseCase {

    private final TransportadorGateway transportadorGateway;

    public UpdateTransportadorUseCaseImpl(TransportadorGateway transportadorGateway) {
        this.transportadorGateway = transportadorGateway;
    }

    @Override
    public Transportador execute(Transportador input) {
        return transportadorGateway.update(input);
    }

}
