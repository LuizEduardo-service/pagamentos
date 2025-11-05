package com.formularios.pagamentos.infra.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.formularios.pagamentos.application.gateways.DepartamentoGateway;
import com.formularios.pagamentos.application.gateways.TransportadorGateway;
import com.formularios.pagamentos.application.gateways.UserGateway;
import com.formularios.pagamentos.application.usecases.User.CreateUserUseCase;
import com.formularios.pagamentos.application.usecases.User.DeleteUserUseCase;
import com.formularios.pagamentos.application.usecases.User.FindAllUsersUseCase;
import com.formularios.pagamentos.application.usecases.User.FindUserByMatriculaUseCase;
import com.formularios.pagamentos.application.usecases.User.FindUserUseCase;
import com.formularios.pagamentos.application.usecases.User.UpdateUserUseCase;
import com.formularios.pagamentos.application.usecases.User.impl.CreateUserUseCaseImpl;
import com.formularios.pagamentos.application.usecases.User.impl.DeleteUserUseCaseImpl;
import com.formularios.pagamentos.application.usecases.User.impl.FindAllUsersUseCaseImpl;
import com.formularios.pagamentos.application.usecases.User.impl.FindUserByMatriculaUseCaseImpl;
import com.formularios.pagamentos.application.usecases.User.impl.FindUserUseCaseImpl;
import com.formularios.pagamentos.application.usecases.User.impl.UpdateUserUseCaseImpl;
import com.formularios.pagamentos.application.usecases.departamento.FindDepartamentoUseCase;
import com.formularios.pagamentos.application.usecases.departamento.impl.FindDepartamentoUseCaseImpl;
import com.formularios.pagamentos.application.usecases.transportador.AddEmailToTransportadorUseCase;
import com.formularios.pagamentos.application.usecases.transportador.CreateTransportadorUseCase;
import com.formularios.pagamentos.application.usecases.transportador.DeleteTransportadorUseCase;
import com.formularios.pagamentos.application.usecases.transportador.FindAllTransportadorUseCase;
import com.formularios.pagamentos.application.usecases.transportador.FindByIdTransportadorUseCase;
import com.formularios.pagamentos.application.usecases.transportador.UpdateTransportadorUseCase;
import com.formularios.pagamentos.application.usecases.transportador.impl.AddEmailToTransportadorUseCaseImpl;
import com.formularios.pagamentos.application.usecases.transportador.impl.CreateTransportadorUseCaseImpl;
import com.formularios.pagamentos.application.usecases.transportador.impl.DeleteTransportadorUseCaseImpl;
import com.formularios.pagamentos.application.usecases.transportador.impl.FindAllTransportadorUseCaseImpl;
import com.formularios.pagamentos.application.usecases.transportador.impl.FindByIdTransportadorUseCaseImpl;
import com.formularios.pagamentos.application.usecases.transportador.impl.UpdateTransportadorUseCaseImpl;
import com.formularios.pagamentos.infra.gateways.DepartamentoReposityGateway;
import com.formularios.pagamentos.infra.gateways.TransportadorRepositoryGateway;
import com.formularios.pagamentos.infra.gateways.UserRepositoryGateway;
import com.formularios.pagamentos.infra.mappers.DepartamentoMapper;
import com.formularios.pagamentos.infra.mappers.TransportadorMapper;
import com.formularios.pagamentos.infra.mappers.UserEntityMapper;
import com.formularios.pagamentos.infra.persistences.repositories.DepartamentoRepository;
import com.formularios.pagamentos.infra.persistences.repositories.EmailRepository;
import com.formularios.pagamentos.infra.persistences.repositories.TransportadorRepository;
import com.formularios.pagamentos.infra.persistences.repositories.UserRepository;

@Configuration
public class BeansConfig {

    @Bean
    public CreateTransportadorUseCase createTransportadorUseCase(TransportadorGateway gateway) {
        return new CreateTransportadorUseCaseImpl(gateway);
    }

    @Bean
    public FindAllTransportadorUseCase allTransportadorUseCase(TransportadorGateway gateway) {
        return new FindAllTransportadorUseCaseImpl(gateway);
    }

    @Bean
    public FindByIdTransportadorUseCase byIdTransportadorUseCase(TransportadorGateway gateway) {
        return new FindByIdTransportadorUseCaseImpl(gateway);
    }

    @Bean
    public UpdateTransportadorUseCase updateTransportadorUseCase(TransportadorGateway gateway) {
        return new UpdateTransportadorUseCaseImpl(gateway);
    }

    @Bean
    public DeleteTransportadorUseCase deleteTransportadorUseCase(TransportadorGateway gateway) {
        return new DeleteTransportadorUseCaseImpl(gateway);
    }

    @Bean
    public AddEmailToTransportadorUseCase addEmailToTransportadorUseCase(TransportadorGateway gateway) {
        return new AddEmailToTransportadorUseCaseImpl(gateway);
    }

    @Bean
    public TransportadorGateway transportadorGateway(TransportadorRepository repository,
            EmailRepository emailRepository, TransportadorMapper transportadorMapper) {
        return new TransportadorRepositoryGateway(repository, emailRepository, transportadorMapper);
    }

    @Bean
    public CreateUserUseCase createUserUseCase(UserGateway gateway) {
        return new CreateUserUseCaseImpl(gateway);
    }

    @Bean
    public UpdateUserUseCase updateUserUseCase(UserGateway gateway) {
        return new UpdateUserUseCaseImpl(gateway);
    }

    @Bean
    public DeleteUserUseCase deleteUserUseCase(UserGateway gateway) {
        return new DeleteUserUseCaseImpl(gateway);
    }

    @Bean
    public FindAllUsersUseCase findAllUsersUseCase(UserGateway gateway) {
        return new FindAllUsersUseCaseImpl(gateway);
    }

    @Bean
    public FindUserUseCase findUserUseCase(UserGateway gateway) {
        return new FindUserUseCaseImpl(gateway);
    }

    @Bean
    public FindUserByMatriculaUseCase findUserByMatriculaUseCase(UserGateway gateway) {
        return new FindUserByMatriculaUseCaseImpl(gateway);
    }

    @Bean
    public UserGateway gateway(UserRepository repository, UserEntityMapper mapper) {
        return new UserRepositoryGateway(repository, mapper);
    }

    @Bean
    public FindDepartamentoUseCase findDepartamentoUseCase(DepartamentoGateway departamentoGateway) {
        return new FindDepartamentoUseCaseImpl(departamentoGateway);
    }

    @Bean
    public DepartamentoGateway departamentoGateway(DepartamentoRepository departamentoRepository,
            DepartamentoMapper departamentoMapper) {
        return new DepartamentoReposityGateway(departamentoRepository, departamentoMapper);
    }

}
