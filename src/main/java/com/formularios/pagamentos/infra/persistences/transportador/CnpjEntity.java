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
@Table(name = "Tbl_Cnpj")
public class CnpjEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(name = "num_cnpj", nullable = false, unique = true)
    private String numCnpj;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "transportador_id")
    private TransportadorEntity transportador;

    public CnpjEntity(String numCnpj) {
        this.numCnpj = numCnpj;
    }

    public CnpjEntity() {
    }

    public Long getId() {
        return Id;
    }

    public String getNumCnpj() {
        return numCnpj;
    }

    public void setNumCnpj(String numCnpj) {
        this.numCnpj = numCnpj;
    }

    public TransportadorEntity getTransportador() {
        return transportador;
    }

    public void setTransportador(TransportadorEntity transportador) {
        this.transportador = transportador;
    }

}
