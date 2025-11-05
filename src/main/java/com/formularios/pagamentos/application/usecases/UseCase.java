package com.formularios.pagamentos.application.usecases;

public interface UseCase<Input, Output> {
    Output execute(Input input);
}
