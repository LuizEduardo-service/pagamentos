package com.formularios.pagamentos.infra.dtos.transportador;

import java.util.List;

public class TransportadorRequestDTO {

    private String razaoSocial;
    private String raizCnpj;
    private String codigoSap;
    private String codigoLn;
    private List<String> emails;
    private List<String> cnpjs;

    public TransportadorRequestDTO(String razaoSocial, String raizCnpj, String codigoSap, String codigoLn,
            List<String> emails, List<String> cnpjs) {
        this.razaoSocial = razaoSocial;
        this.raizCnpj = raizCnpj;
        this.codigoSap = codigoSap;
        this.codigoLn = codigoLn;
        this.emails = emails;
        this.cnpjs = cnpjs;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public String getRaizCnpj() {
        return raizCnpj;
    }

    public String getCodigoSap() {
        return codigoSap;
    }

    public String getCodigoLn() {
        return codigoLn;
    }

    public List<String> getEmails() {
        return emails;
    }

    public List<String> getCnpjs() {
        return cnpjs;
    }

}
