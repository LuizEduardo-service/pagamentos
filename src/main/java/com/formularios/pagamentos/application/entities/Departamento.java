package com.formularios.pagamentos.application.entities;

import java.io.Serial;
import java.io.Serializable;

public class Departamento implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    Long id;
    String descricao;

    public Departamento() {
    }

    public Departamento(Long id, String descricao) {
        this.id = id;
        this.descricao = descricao;
    }

    public static long getSerialversionuid() {
        return serialVersionUID;
    }

    public String getDescricao() {
        return descricao;
    }

    public Long getId() {
        return id;
    }

}
