package com.formularios.pagamentos.application.usecases.transportador.impl;

import com.formularios.pagamentos.application.gateways.TransportadorGateway;
import com.formularios.pagamentos.application.usecases.transportador.DeleteTransportadorUseCase;

public class DeleteTransportadorUseCaseImpl implements DeleteTransportadorUseCase {

    private final TransportadorGateway transportadorGateway;

    public DeleteTransportadorUseCaseImpl(TransportadorGateway transportadorGateway) {
        this.transportadorGateway = transportadorGateway;
    }

    @Override
    public Void execute(Long input) {
        transportadorGateway.delete(input);
        return null;
    }

}
