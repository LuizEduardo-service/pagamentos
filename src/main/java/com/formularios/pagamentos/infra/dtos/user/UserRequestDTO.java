package com.formularios.pagamentos.infra.dtos.user;

import com.formularios.pagamentos.application.enums.EnumFilial;
import com.formularios.pagamentos.application.enums.EnumPerfil;

public record UserRequestDTO(
        String matricula,
        String nome,
        String email,
        EnumFilial filial,
        EnumPerfil perfil,
        Long departamento,
        String senha,
        String gestor_matricula

) {

}
