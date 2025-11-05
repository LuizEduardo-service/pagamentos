package com.formularios.pagamentos.infra.gateways;

import java.util.List;
import java.util.stream.Collectors;

import com.formularios.pagamentos.application.entities.Email;
import com.formularios.pagamentos.application.entities.Transportador;
import com.formularios.pagamentos.application.gateways.TransportadorGateway;
import com.formularios.pagamentos.infra.mappers.TransportadorMapper;
import com.formularios.pagamentos.infra.persistences.repositories.EmailRepository;
import com.formularios.pagamentos.infra.persistences.repositories.TransportadorRepository;
import com.formularios.pagamentos.infra.persistences.transportador.EmailEntity;
import com.formularios.pagamentos.infra.persistences.transportador.TransportadorEntity;

public class TransportadorRepositoryGateway implements TransportadorGateway {

    private final TransportadorRepository repository;
    private final EmailRepository emailRepository;
    private final TransportadorMapper transportadorMapper;

    public TransportadorRepositoryGateway(TransportadorRepository repository, EmailRepository emailRepository,
            TransportadorMapper transportadorMapper) {
        this.repository = repository;
        this.emailRepository = emailRepository;
        this.transportadorMapper = transportadorMapper;
    }

    @Override
    public Transportador create(Transportador object) {
        TransportadorEntity entity = transportadorMapper.toEntity(object);
        TransportadorEntity newTransportador = repository.save(entity);
        return transportadorMapper.toDomain(newTransportador);

    }

    @Override
    public Transportador update(Transportador object) {

        if (!repository.existsById(object.getId())) {
            throw new RuntimeException("Transportador not exists.");
        }

        TransportadorEntity entity = transportadorMapper.toEntity(object);
        TransportadorEntity updatedTransportador = repository.save(entity);
        return transportadorMapper.toDomain(updatedTransportador);
    }

    @Override
    public Transportador findById(Long id) {
        TransportadorEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transportador not found."));
        return transportadorMapper.toDomain(entity);

    }

    @Override
    public void delete(Long id) {
        TransportadorEntity entity = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transportador not found"));
        repository.delete(entity);
    }

    @Override
    public List<Transportador> findAll() {
        List<TransportadorEntity> entities = repository.findAll();
        return entities.stream().map(transportadorMapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public Void createEmail(Long transportadorId, Email email) {

        TransportadorEntity transportadorEntity = repository.findById(transportadorId)
                .orElseThrow(() -> new RuntimeException("Transportador not found."));

        EmailEntity newEmail = new EmailEntity(email.getEmail(), transportadorEntity);
        emailRepository.save(newEmail);
        return null;
    }

}
