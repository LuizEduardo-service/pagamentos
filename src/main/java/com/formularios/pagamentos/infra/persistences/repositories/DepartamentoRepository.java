package com.formularios.pagamentos.infra.persistences.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.formularios.pagamentos.infra.persistences.departamento.DepartamentoEntity;

public interface DepartamentoRepository extends JpaRepository<DepartamentoEntity, Long> {

}
