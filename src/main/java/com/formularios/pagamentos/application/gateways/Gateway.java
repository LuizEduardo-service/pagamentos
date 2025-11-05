package com.formularios.pagamentos.application.gateways;

import java.util.List;

public interface Gateway<T> {

    T create(T object);

    T update(T object);

    T findById(Long id);

    void delete(Long id);

    List<T> findAll();

}
