package com.formularios.pagamentos.infra.persistences.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.formularios.pagamentos.infra.persistences.transportador.TransportadorEntity;

public interface TransportadorRepository extends JpaRepository<TransportadorEntity, Long> {

}
