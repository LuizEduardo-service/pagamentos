package com.formularios.pagamentos.infra.persistences.transportador;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Tbl_email_transportador")
public class EmailEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "transportador_id")
    private TransportadorEntity transportador;

    public EmailEntity() {

    }

    public EmailEntity(String email, TransportadorEntity transportador) {
        this.email = email;
        this.transportador = transportador;
    }

    public EmailEntity(Long id, String email, TransportadorEntity transportador) {
        this.id = id;
        this.email = email;
        this.transportador = transportador;
    }

    public EmailEntity(String email) {
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public TransportadorEntity getTransportador() {
        return transportador;
    }

    public void setTransportador(TransportadorEntity transportador) {
        this.transportador = transportador;
    }

}
