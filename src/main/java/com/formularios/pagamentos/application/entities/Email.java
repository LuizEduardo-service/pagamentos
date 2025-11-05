package com.formularios.pagamentos.application.entities;

import java.util.regex.Pattern;

public class Email {

    private final String email;

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public Email(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email Vazio!");
        }

        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("Formato Invalido");
        }
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return email;
    }

}
