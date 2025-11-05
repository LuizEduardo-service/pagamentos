package com.formularios.pagamentos.application.entities;

import java.io.Serial;
import java.io.Serializable;

import com.formularios.pagamentos.application.enums.EnumFilial;
import com.formularios.pagamentos.application.enums.EnumPerfil;

public class User implements Serializable {

        @Serial
        private static final long serialVersionUID = 1L;
        Long id;
        String matricula;
        String nome;
        String email;
        EnumFilial filial;
        EnumPerfil perfil;
        Departamento departamento;
        String senha;
        Long gestorId;

        public User(String matricula, String nome, String email, EnumFilial filial, EnumPerfil perfil,
                        Departamento departamento, String senha) {

                this.matricula = matricula;
                this.nome = nome;
                this.email = email;
                this.filial = filial;
                this.perfil = perfil;
                this.departamento = departamento;
                this.senha = senha;

        }

        public User(Long id, String matricula, String nome, String email, EnumFilial filial, EnumPerfil perfil,
                        Departamento departamento, String senha, Long gestor) {
                this.id = id;
                this.matricula = matricula;
                this.nome = nome;
                this.email = email;
                this.filial = filial;
                this.perfil = perfil;
                this.departamento = departamento;
                this.senha = senha;
                this.gestorId = gestor;
        }

        public static long getSerialversionuid() {
                return serialVersionUID;
        }

        public Long getId() {
                return id;
        }

        public void setId(Long id) {
                this.id = id;
        }

        public String getMatricula() {
                return matricula;
        }

        public void setMatricula(String matricula) {
                this.matricula = matricula;
        }

        public String getNome() {
                return nome;
        }

        public void setNome(String nome) {
                this.nome = nome;
        }

        public String getEmail() {
                return email;
        }

        public void setEmail(String email) {
                this.email = email;
        }

        public EnumFilial getFilial() {
                return filial;
        }

        public void setFilial(EnumFilial filial) {
                this.filial = filial;
        }

        public EnumPerfil getPerfil() {
                return perfil;
        }

        public void setPerfil(EnumPerfil perfil) {
                this.perfil = perfil;
        }

        public Departamento getDepartamento() {
                return departamento;
        }

        public void setDepartamento(Departamento departamento) {
                this.departamento = departamento;
        }

        public String getSenha() {
                return senha;
        }

        public void setSenha(String senha) {
                this.senha = senha;
        }

        public Long getGestorId() {
                return gestorId;
        }

        public void setGestorId(Long gestorId) {
                this.gestorId = gestorId;
        }

}
