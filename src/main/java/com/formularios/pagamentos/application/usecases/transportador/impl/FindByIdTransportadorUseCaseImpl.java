package com.formularios.pagamentos.application.usecases.transportador.impl;

import com.formularios.pagamentos.application.entities.Transportador;
import com.formularios.pagamentos.application.gateways.TransportadorGateway;
import com.formularios.pagamentos.application.usecases.transportador.FindByIdTransportadorUseCase;

public class FindByIdTransportadorUseCaseImpl implements FindByIdTransportadorUseCase {

    private final TransportadorGateway transportadorGateway;

    public FindByIdTransportadorUseCaseImpl(TransportadorGateway transportadorGateway) {
        this.transportadorGateway = transportadorGateway;
    }

    @Override
    public Transportador execute(Long input) {
        return transportadorGateway.findById(input);
    }

}
