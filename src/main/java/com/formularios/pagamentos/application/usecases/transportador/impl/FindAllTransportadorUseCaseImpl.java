package com.formularios.pagamentos.application.usecases.transportador.impl;

import java.util.List;

import com.formularios.pagamentos.application.entities.Transportador;
import com.formularios.pagamentos.application.gateways.TransportadorGateway;
import com.formularios.pagamentos.application.usecases.transportador.FindAllTransportadorUseCase;

public class FindAllTransportadorUseCaseImpl implements FindAllTransportadorUseCase {

    private final TransportadorGateway transportadorGateway;

    public FindAllTransportadorUseCaseImpl(TransportadorGateway transportadorGateway) {
        this.transportadorGateway = transportadorGateway;
    }

    @Override
    public List<Transportador> execute(Void input) {
        return transportadorGateway.findAll();
    }

}
