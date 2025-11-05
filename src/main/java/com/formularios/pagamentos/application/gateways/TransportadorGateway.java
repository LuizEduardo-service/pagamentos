package com.formularios.pagamentos.application.gateways;

import com.formularios.pagamentos.application.entities.Email;
import com.formularios.pagamentos.application.entities.Transportador;

public interface TransportadorGateway extends Gateway<Transportador> {

    Void createEmail(Long transportadorId, Email email);

}
