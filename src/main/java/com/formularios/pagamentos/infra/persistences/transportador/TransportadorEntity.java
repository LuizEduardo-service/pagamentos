package com.formularios.pagamentos.infra.persistences.transportador;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Tbl_Transportador")
public class TransportadorEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "razao_social", nullable = false, unique = true)
    private String razaoSocial;

    @Column(name = "raiz_cnpj", nullable = false, unique = true)
    private String raizCnpj;

    @Column(name = "codigo_sap")
    private String codigoSap;

    @Column(name = "codigo_ln")
    private String codigoLn;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "email_id")
    private List<EmailEntity> emails;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinColumn(name = "cnpj_id")
    private List<CnpjEntity> cnpjs;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public TransportadorEntity() {
    }

    public TransportadorEntity(Long id, String razaoSocial, String raizCnpj, String codigoSap, String codigoLn,
            List<EmailEntity> emails, List<CnpjEntity> cnpjs) {
        this.id = id;
        this.razaoSocial = razaoSocial;
        this.raizCnpj = raizCnpj;
        this.codigoSap = codigoSap;
        this.codigoLn = codigoLn;
        this.emails = emails;
        this.cnpjs = cnpjs;
    }

    public TransportadorEntity(String razaoSocial, String raizCnpj, String codigoSap, String codigoLn,
            List<EmailEntity> emails, List<CnpjEntity> cnpjs) {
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

    public List<EmailEntity> getEmails() {
        return emails;
    }

    public void setEmails(List<EmailEntity> emails) {
        this.emails = emails;
    }

    public List<CnpjEntity> getCnpjs() {
        return cnpjs;
    }

    public void setCnpjs(List<CnpjEntity> cnpjs) {
        this.cnpjs = cnpjs;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

}
