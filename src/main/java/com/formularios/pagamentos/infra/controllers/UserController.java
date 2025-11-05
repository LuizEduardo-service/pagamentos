package com.formularios.pagamentos.infra.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.formularios.pagamentos.application.entities.Departamento;
import com.formularios.pagamentos.application.entities.User;
import com.formularios.pagamentos.application.usecases.User.CreateUserUseCase;
import com.formularios.pagamentos.application.usecases.User.DeleteUserUseCase;
import com.formularios.pagamentos.application.usecases.User.FindAllUsersUseCase;
import com.formularios.pagamentos.application.usecases.User.FindUserByMatriculaUseCase;
import com.formularios.pagamentos.application.usecases.User.FindUserUseCase;
import com.formularios.pagamentos.application.usecases.User.UpdateUserUseCase;
import com.formularios.pagamentos.application.usecases.departamento.FindDepartamentoUseCase;
import com.formularios.pagamentos.infra.dtos.user.UserRequestDTO;
import com.formularios.pagamentos.infra.dtos.user.UserResponseDTO;
import com.formularios.pagamentos.infra.mappers.UserEntityMapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/user")
public class UserController {

    private final CreateUserUseCase createUserUseCase;
    private final UpdateUserUseCase updateUserUseCase;
    private final DeleteUserUseCase deleteUserUseCase;
    private final FindUserUseCase findUserUseCase;
    private final FindUserByMatriculaUseCase byMatriculaUseCase;
    private final UserEntityMapper entityMapper;
    private final FindAllUsersUseCase findAllUsersUseCase;
    private final FindDepartamentoUseCase findDepartamentoUseCase;

    public UserController(CreateUserUseCase createUserUseCase, UpdateUserUseCase updateUserUseCase,
            DeleteUserUseCase deleteUserUseCase, FindUserUseCase findUserUseCase,
            FindUserByMatriculaUseCase byMatriculaUseCase, UserEntityMapper entityMapper,
            FindAllUsersUseCase findAllUsersUseCase, FindDepartamentoUseCase findDepartamentoUseCase) {
        this.createUserUseCase = createUserUseCase;
        this.updateUserUseCase = updateUserUseCase;
        this.deleteUserUseCase = deleteUserUseCase;
        this.findUserUseCase = findUserUseCase;
        this.byMatriculaUseCase = byMatriculaUseCase;
        this.entityMapper = entityMapper;
        this.findAllUsersUseCase = findAllUsersUseCase;
        this.findDepartamentoUseCase = findDepartamentoUseCase;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> create(@RequestBody UserRequestDTO dto) {

        Departamento departamento = findDepartamentoUseCase.execute(dto.departamento());
        User user = new User(dto.matricula(), dto.nome(), dto.email(), dto.filial(), dto.perfil(), departamento,
                dto.senha());
        // User user = this.entityMapper.requestDTOtoDomainObj(dto);
        User gestor = byMatriculaUseCase.execute(dto.gestor_matricula());
        user.setGestorId(gestor.getGestorId());
        user.setDepartamento(departamento);
        User newUser = createUserUseCase.execute(user);

        return ResponseEntity.status(HttpStatus.CREATED).body(entityMapper.domainObjToResponseDTO(newUser, gestor));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> update(@PathVariable Long id, @RequestBody UserRequestDTO dto) {

        User existsUser = findUserUseCase.execute(id);
        if (existsUser == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        Departamento departamento = findDepartamentoUseCase.execute(dto.departamento());
        User gestor = byMatriculaUseCase.execute(dto.gestor_matricula());
        existsUser.setMatricula(dto.matricula());
        existsUser.setNome(dto.nome());
        existsUser.setEmail(dto.email());
        existsUser.setFilial(dto.filial());
        existsUser.setPerfil(dto.perfil());
        existsUser.setSenha(dto.senha());
        existsUser.setDepartamento(departamento);
        existsUser.setGestorId(gestor.getId());
        User updateUser = updateUserUseCase.execute(existsUser);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(entityMapper.domainObjToResponseDTO(updateUser, gestor));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> findById(@PathVariable Long id) {
        User user = findUserUseCase.execute(id);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        User gestor = (user.getGestorId() != null)
                ? findUserUseCase.execute(user.getGestorId())
                : null;

        return ResponseEntity.status(HttpStatus.OK).body(entityMapper.domainObjToResponseDTO(user, gestor));
    }

    @GetMapping("/matricula/{matricula}")
    public ResponseEntity<UserResponseDTO> findByMatricula(@PathVariable String matricula) {
        User user = byMatriculaUseCase.execute(matricula);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        User gestor = (user.getGestorId() != null)
                ? findUserUseCase.execute(user.getGestorId())
                : null;

        return ResponseEntity.status(HttpStatus.OK).body(entityMapper.domainObjToResponseDTO(user, gestor));
    }

    @GetMapping()
    public ResponseEntity<List<UserResponseDTO>> findAll() {
        List<UserResponseDTO> dtos = findAllUsersUseCase.execute(null)
                .stream()
                .map(user -> {
                    if (user != null) {
                        User gestor = findUserUseCase.execute(user.getGestorId());
                        return entityMapper.domainObjToResponseDTO(user, gestor);
                    } else {
                        return null;
                    }
                })
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deleteUserUseCase.execute(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
