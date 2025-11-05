package com.formularios.pagamentos.infra.mappers;

import org.springframework.stereotype.Component;

import com.formularios.pagamentos.application.entities.Departamento;
import com.formularios.pagamentos.infra.persistences.departamento.DepartamentoEntity;

@Component
public class DepartamentoMapper {

    public Departamento toEntityToObjDomain(DepartamentoEntity departamentoEntity) {
        return new Departamento(
                departamentoEntity.getId(),
                departamentoEntity.getDescricao());
    }

    public DepartamentoEntity ToObjDomainToEntity(Departamento departamento) {
        return new DepartamentoEntity(
                departamento.getId(),
                departamento.getDescricao());
    }

}
