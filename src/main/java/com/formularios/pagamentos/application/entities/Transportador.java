package com.formularios.pagamentos.application.entities;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

public class Transportador implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long id;
    private String razaoSocial;
    private String raizCnpj;
    private String codigoSap;
    private String codigoLn;
    private List<Email> emails;
    private List<Cnpj> cnpjs;

    public Transportador() {

    }

    public Transportador(String razaoSocial, String raizCnpj, String codigoSap, String codigoLn,
            List<Email> emails, List<Cnpj> cnpjs) {

        this.razaoSocial = razaoSocial;
        this.raizCnpj = raizCnpj;
        this.codigoSap = codigoSap;
        this.codigoLn = codigoLn;
        this.emails = emails;
        this.cnpjs = cnpjs;
    }

    public Transportador(Long id, String razaoSocial, String raizCnpj, String codigoSap, String codigoLn,
            List<Email> emails, List<Cnpj> cnpjs) {
        this.id = id;
        this.razaoSocial = razaoSocial;
        this.raizCnpj = raizCnpj;
        this.codigoSap = codigoSap;
        this.codigoLn = codigoLn;
        this.emails = emails;
        this.cnpjs = cnpjs;
    }

    public void adicionarEmail(Email email) {
        this.emails.add(email);
    }

    public void adicionarCnpj(Cnpj cnpj) {
        this.cnpjs.add(cnpj);
    }

    public Long getId() {
        return id;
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

    public List<Email> getEmail() {
        return emails;
    }

    public List<Cnpj> getCnpj() {
        return cnpjs;
    }

}
