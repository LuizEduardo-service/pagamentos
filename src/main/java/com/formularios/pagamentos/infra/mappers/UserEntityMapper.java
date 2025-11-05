package com.formularios.pagamentos.infra.mappers;

import org.springframework.stereotype.Component;

import com.formularios.pagamentos.application.entities.User;
import com.formularios.pagamentos.infra.dtos.user.GestorDTO;
// import com.formularios.pagamentos.infra.dtos.user.UserRequestDTO;
import com.formularios.pagamentos.infra.dtos.user.UserResponseDTO;
import com.formularios.pagamentos.infra.persistences.user.UserEntity;

@Component
public class UserEntityMapper {

    private final DepartamentoMapper departamentoMapper;

    public UserEntityMapper(DepartamentoMapper departamentoMapper) {
        this.departamentoMapper = departamentoMapper;
    }

    // public User requestDTOtoDomainObj(UserRequestDTO dto) {

    // return new User(
    // dto.matricula(),
    // dto.nome(),
    // dto.email(),
    // dto.filial(),
    // dto.perfil(),
    // dto.departamento(),
    // dto.senha());
    // }

    public User domainDBToDomainObj(UserEntity entity) {
        return new User(
                entity.getId(),
                entity.getMatricula(),
                entity.getNome(),
                entity.getEmail(),
                entity.getFilial(),
                entity.getPerfil(),
                departamentoMapper.toEntityToObjDomain(entity.getDepartamento()),
                entity.getSenha(),
                entity.getGestorId());
    }

    public UserEntity domainObjToEntity(User user) {
        return new UserEntity(
                user.getId(),
                user.getMatricula(),
                user.getNome(),
                user.getEmail(),
                user.getFilial(),
                user.getPerfil(),
                departamentoMapper.ToObjDomainToEntity(user.getDepartamento()),
                user.getSenha(),
                user.getGestorId());
    }

    public UserResponseDTO domainObjToResponseDTO(User user, User gestor) {
        GestorDTO gestorDto = (gestor != null) ? new GestorDTO(gestor.getMatricula(), gestor.getNome()) : null;
        return new UserResponseDTO(
                user.getMatricula(),
                user.getNome(),
                user.getEmail(),
                user.getFilial(),
                user.getPerfil(),
                user.getDepartamento(),
                gestorDto);
    }

}
