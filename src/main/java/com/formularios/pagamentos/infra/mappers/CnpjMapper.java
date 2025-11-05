package com.formularios.pagamentos.infra.mappers;

import org.springframework.stereotype.Component;

import com.formularios.pagamentos.application.entities.Cnpj;
import com.formularios.pagamentos.infra.persistences.transportador.CnpjEntity;

@Component
public class CnpjMapper {

    public static Cnpj toDomain(CnpjEntity cnpjEntity) {
        return new Cnpj(cnpjEntity.getNumCnpj());
    }

    public static CnpjEntity toEntity(Cnpj cnpj) {
        return new CnpjEntity(cnpj.getNumCnpj());
    }

}
