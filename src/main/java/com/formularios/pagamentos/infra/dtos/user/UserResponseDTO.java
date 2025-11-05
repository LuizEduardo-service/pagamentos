package com.formularios.pagamentos.infra.dtos.user;

import com.formularios.pagamentos.application.entities.Departamento;
import com.formularios.pagamentos.application.enums.EnumFilial;
import com.formularios.pagamentos.application.enums.EnumPerfil;

public record UserResponseDTO(
                String matricula,
                String nome,
                String email,
                EnumFilial filial,
                EnumPerfil perfil,
                Departamento departamento,
                GestorDTO gestor) {

}
