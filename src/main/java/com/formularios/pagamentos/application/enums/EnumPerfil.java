package com.formularios.pagamentos.application.enums;

public enum EnumPerfil {

    ADMIN("Administrador"),
    USER("Usuário");

    private final String perfil;

    private EnumPerfil(String perfil) {
        this.perfil = perfil;
    }

    public String getPerfil() {
        return perfil;
    }

}
