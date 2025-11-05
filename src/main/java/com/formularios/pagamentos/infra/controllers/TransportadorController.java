package com.formularios.pagamentos.infra.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.formularios.pagamentos.application.entities.Transportador;
import com.formularios.pagamentos.application.usecases.transportador.AddEmailToTransportadorUseCase;
import com.formularios.pagamentos.application.usecases.transportador.CreateTransportadorUseCase;
import com.formularios.pagamentos.application.usecases.transportador.DeleteTransportadorUseCase;
import com.formularios.pagamentos.application.usecases.transportador.FindAllTransportadorUseCase;
import com.formularios.pagamentos.application.usecases.transportador.FindByIdTransportadorUseCase;
import com.formularios.pagamentos.application.usecases.transportador.UpdateTransportadorUseCase;
import com.formularios.pagamentos.infra.dtos.email.EmailRequestDTO;
import com.formularios.pagamentos.infra.dtos.transportador.TransportadorDTO;
import com.formularios.pagamentos.infra.dtos.transportador.TransportadorRequestDTO;
import com.formularios.pagamentos.infra.dtos.transportador.TransportadorResponseDTO;
import com.formularios.pagamentos.infra.mappers.TransportadorMapper;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/transportador")
public class TransportadorController {

    private final CreateTransportadorUseCase createTransportadorUseCase;
    private final UpdateTransportadorUseCase updateTransportadorUseCase;
    private final DeleteTransportadorUseCase deleteTransportadorUseCase;
    private final FindAllTransportadorUseCase findAllTransportadorUseCase;
    private final FindByIdTransportadorUseCase findByIdTransportadorUseCase;
    private final AddEmailToTransportadorUseCase addEmailToTransportadorUseCase;
    private final TransportadorMapper mapper;

    public TransportadorController(CreateTransportadorUseCase createTransportadorUseCase,
            UpdateTransportadorUseCase updateTransportadorUseCase,
            DeleteTransportadorUseCase deleteTransportadorUseCase,
            FindAllTransportadorUseCase findAllTransportadorUseCase,
            FindByIdTransportadorUseCase findByIdTransportadorUseCase,
            AddEmailToTransportadorUseCase addEmailToTransportadorUseCase,
            TransportadorMapper mapper) {
        this.createTransportadorUseCase = createTransportadorUseCase;
        this.updateTransportadorUseCase = updateTransportadorUseCase;
        this.deleteTransportadorUseCase = deleteTransportadorUseCase;
        this.findAllTransportadorUseCase = findAllTransportadorUseCase;
        this.findByIdTransportadorUseCase = findByIdTransportadorUseCase;
        this.addEmailToTransportadorUseCase = addEmailToTransportadorUseCase;
        this.mapper = mapper;
    }

    @GetMapping
    public ResponseEntity<List<TransportadorResponseDTO>> findAll() {

        List<TransportadorResponseDTO> dtos = findAllTransportadorUseCase.execute(null)
                .stream()
                .map(mapper::toResponseDTO)
                .toList();

        return ResponseEntity.status(HttpStatus.OK).body(dtos);

    }

    @PostMapping
    public ResponseEntity<TransportadorResponseDTO> create(@RequestBody TransportadorDTO dto) {
        Transportador transportador = mapper.dtoToDomain(dto);
        Transportador newTransportador = createTransportadorUseCase.execute(transportador);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponseDTO(newTransportador));

    }

    @PutMapping("/{id}")
    public ResponseEntity<TransportadorResponseDTO> update(@PathVariable long id,
            @RequestBody TransportadorRequestDTO dto) {

        Optional<Transportador> objectExist = Optional.ofNullable(findByIdTransportadorUseCase.execute(id));

        if (objectExist.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        Transportador transportador = mapper.requestToDomain(dto, objectExist.get().getId());
        Transportador newTransportador = updateTransportadorUseCase.execute(transportador);
        return ResponseEntity.status(HttpStatus.OK).body(mapper.toResponseDTO(newTransportador));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        deleteTransportadorUseCase.execute(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PostMapping("/{id}/create-email")
    public ResponseEntity<Void> createEmail(@PathVariable long id, @RequestBody EmailRequestDTO dto) {
        Transportador transportador = findByIdTransportadorUseCase.execute(id);
        addEmailToTransportadorUseCase.execute(null, id);
        return null;
    }
}
