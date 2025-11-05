package com.formularios.pagamentos.infra.gateways;

import java.util.List;
import java.util.stream.Collectors;

import com.formularios.pagamentos.application.entities.User;
import com.formularios.pagamentos.application.gateways.UserGateway;
import com.formularios.pagamentos.infra.mappers.UserEntityMapper;
import com.formularios.pagamentos.infra.persistences.repositories.UserRepository;
import com.formularios.pagamentos.infra.persistences.user.UserEntity;

public class UserRepositoryGateway implements UserGateway {

    private final UserRepository repository;
    private final UserEntityMapper mapper;

    public UserRepositoryGateway(UserRepository repository, UserEntityMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public User create(User object) {
        UserEntity entity = mapper.domainObjToEntity(object);
        UserEntity newUser = repository.save(entity);
        return mapper.domainDBToDomainObj(newUser);
    }

    @Override
    public User update(User object) {
        UserEntity entity = mapper.domainObjToEntity(object);
        UserEntity updatedUser = repository.save(entity);
        return mapper.domainDBToDomainObj(updatedUser);

    }

    @Override
    public User findById(Long id) {
        UserEntity entity = repository.findById(id).orElseThrow(() -> new RuntimeException("User not Found."));
        return mapper.domainDBToDomainObj(entity);
    }

    @Override
    public void delete(Long id) {
        UserEntity entity = repository.findById(id).orElseThrow(() -> new RuntimeException("User not found."));
        repository.delete(entity);
    }

    @Override
    public List<User> findAll() {
        List<UserEntity> entities = repository.findAll();
        List<User> users = entities.stream().map(mapper::domainDBToDomainObj).collect(Collectors.toList());
        return users;
    }

    @Override
    public User findByMatricula(String matricula) {
        UserEntity entity = repository.findUserByMatricula(matricula);
        return mapper.domainDBToDomainObj(entity);
    }

}
