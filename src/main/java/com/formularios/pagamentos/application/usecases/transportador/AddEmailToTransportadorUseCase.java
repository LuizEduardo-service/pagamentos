package com.formularios.pagamentos.application.usecases.transportador;

import com.formularios.pagamentos.application.entities.Email;

public interface AddEmailToTransportadorUseCase {
    Void execute(Email email, long id);
}
