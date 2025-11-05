package com.formularios.pagamentos.infra.dtos.transportador;

import java.util.List;

public class TransportadorResponseDTO {

    private Long id;
    private String razaoSocial;
    private String raizCnpj;
    private String codigoSap;
    private String codigoLn;
    private List<String> emails;
    private List<String> cnpjs;

    public TransportadorResponseDTO(Long id, String razaoSocial, String raizCnpj, String codigoSap, String codigoLn,
            List<String> emails, List<String> cnpjs) {
        this.id = id;
        this.razaoSocial = razaoSocial;
        this.raizCnpj = raizCnpj;
        this.codigoSap = codigoSap;
        this.codigoLn = codigoLn;
        this.emails = emails;
        this.cnpjs = cnpjs;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public void setRazaoSocial(String razaoSocial) {
        this.razaoSocial = razaoSocial;
    }

    public String getRaizCnpj() {
        return raizCnpj;
    }

    public void setRaizCnpj(String raizCnpj) {
        this.raizCnpj = raizCnpj;
    }

    public String getCodigoSap() {
        return codigoSap;
    }

    public void setCodigoSap(String codigoSap) {
        this.codigoSap = codigoSap;
    }

    public String getCodigoLn() {
        return codigoLn;
    }

    public void setCodigoLn(String codigoLn) {
        this.codigoLn = codigoLn;
    }

    public List<String> getEmails() {
        return emails;
    }

    public void setEmails(List<String> emails) {
        this.emails = emails;
    }

    public List<String> getCnpjs() {
        return cnpjs;
    }

    public void setCnpjs(List<String> cnpjs) {
        this.cnpjs = cnpjs;
    }

}
