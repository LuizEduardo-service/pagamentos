package com.formularios.pagamentos.infra.mappers;

import org.springframework.stereotype.Component;

import com.formularios.pagamentos.application.entities.Email;
import com.formularios.pagamentos.infra.persistences.transportador.EmailEntity;

@Component
public class EmailMapper {

    public static Email toDomain(EmailEntity emailEntity) {
        return new Email(emailEntity.getEmail());
    }

    public static EmailEntity toEntity(Email email) {
        return new EmailEntity(email.getEmail());
    }

}
