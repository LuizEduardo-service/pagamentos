package com.formularios.pagamentos.infra.gateways;

import java.util.List;

import com.formularios.pagamentos.application.entities.Departamento;
import com.formularios.pagamentos.application.gateways.DepartamentoGateway;
import com.formularios.pagamentos.infra.mappers.DepartamentoMapper;
import com.formularios.pagamentos.infra.persistences.departamento.DepartamentoEntity;
import com.formularios.pagamentos.infra.persistences.repositories.DepartamentoRepository;

public class DepartamentoReposityGateway implements DepartamentoGateway {

    private final DepartamentoRepository departamentoRepository;
    private final DepartamentoMapper departamentoMapper;

    public DepartamentoReposityGateway(DepartamentoRepository departamentoRepository,
            DepartamentoMapper departamentoMapper) {
        this.departamentoRepository = departamentoRepository;
        this.departamentoMapper = departamentoMapper;
    }

    @Override
    public Departamento create(Departamento object) {
        DepartamentoEntity departamentoEntity = departamentoMapper.ToObjDomainToEntity(object);
        DepartamentoEntity newDepartamento = departamentoRepository.save(departamentoEntity);
        return departamentoMapper.toEntityToObjDomain(newDepartamento);
    }

    @Override
    public Departamento update(Departamento object) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public Departamento findById(Long id) {
        DepartamentoEntity entity = this.departamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found."));
        Departamento departamento = this.departamentoMapper.toEntityToObjDomain(entity);
        return departamento;

    }

    @Override
    public void delete(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public List<Departamento> findAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

}
