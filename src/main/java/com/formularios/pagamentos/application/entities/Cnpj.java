package com.formularios.pagamentos.application.entities;

public class Cnpj {

    private final String numCnpj;

    public Cnpj(String cnpj) {

        if (cnpj == null || cnpj.isBlank()) {
            throw new IllegalArgumentException("Cnpj Vazio!");
        }

        String cnpjApenasDigitos = apenasDigitos(cnpj);

        if (cnpjApenasDigitos.chars().distinct().count() == 1) {
            throw new IllegalArgumentException("Cnpj invalido");
        }

        if (cnpjApenasDigitos == null || cnpjApenasDigitos.length() != 14) {
            throw new IllegalArgumentException("Quantidade de caracteres invalida!");
        }

        this.numCnpj = cnpjApenasDigitos;

    }

    @Override
    public String toString() {
        return numCnpj.replaceFirst("(\\d{2})(\\d{3})(\\d{3})(\\d{4})(\\d{2})",
                "$1.$2.$3/$4-$5");
    }

    private String apenasDigitos(String cnpj) {
        return cnpj.replaceAll("\\D+", "");
    }

    public String getNumCnpj() {
        return numCnpj;
    }

}
