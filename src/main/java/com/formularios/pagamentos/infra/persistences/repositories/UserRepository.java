package com.formularios.pagamentos.infra.persistences.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.formularios.pagamentos.infra.persistences.user.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {

    UserEntity findUserByMatricula(String matricula);

}
