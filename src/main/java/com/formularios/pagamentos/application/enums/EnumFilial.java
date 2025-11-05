package com.formularios.pagamentos.application.enums;

public enum EnumFilial {

    JUNDIAI_1200(1200, "Jundiai");

    private final Integer numFilial;
    private final String descricao;

    EnumFilial(Integer numFilial, String descricao) {
        this.numFilial = numFilial;
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public Integer getNumFilial() {
        return numFilial;
    }

}
