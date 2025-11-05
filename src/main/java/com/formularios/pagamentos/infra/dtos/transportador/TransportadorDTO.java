package com.formularios.pagamentos.infra.dtos.transportador;

import java.util.List;

public record TransportadorDTO(
        String razaoSocial,
        String raizCnpj,
        String codigoSap,
        String codigoLn

) {

}
