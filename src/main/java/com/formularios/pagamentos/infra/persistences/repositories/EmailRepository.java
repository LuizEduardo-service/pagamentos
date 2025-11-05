package com.formularios.pagamentos.infra.persistences.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.formularios.pagamentos.infra.persistences.transportador.EmailEntity;

public interface EmailRepository extends JpaRepository<EmailEntity, Long> {

}
