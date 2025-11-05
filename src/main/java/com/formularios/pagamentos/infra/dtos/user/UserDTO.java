package com.formularios.pagamentos.infra.dtos.user;

import com.formularios.pagamentos.application.entities.Departamento;
import com.formularios.pagamentos.application.enums.EnumFilial;
import com.formularios.pagamentos.application.enums.EnumPerfil;
import com.formularios.pagamentos.infra.persistences.user.UserEntity;

public record UserDTO(
        Long id,
        String matricula,
        String nome,
        String email,
        EnumFilial filial,
        EnumPerfil perfil,
        Departamento departamento,
        String senha,
        UserEntity gestor

) {

}
