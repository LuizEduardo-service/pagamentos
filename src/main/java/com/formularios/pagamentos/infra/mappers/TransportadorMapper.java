package com.formularios.pagamentos.infra.mappers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.formularios.pagamentos.application.entities.Cnpj;
import com.formularios.pagamentos.application.entities.Email;
import com.formularios.pagamentos.application.entities.Transportador;
import com.formularios.pagamentos.infra.dtos.transportador.TransportadorDTO;
import com.formularios.pagamentos.infra.dtos.transportador.TransportadorRequestDTO;
import com.formularios.pagamentos.infra.dtos.transportador.TransportadorResponseDTO;
import com.formularios.pagamentos.infra.persistences.transportador.CnpjEntity;
import com.formularios.pagamentos.infra.persistences.transportador.EmailEntity;
import com.formularios.pagamentos.infra.persistences.transportador.TransportadorEntity;

@Component
public class TransportadorMapper {

        public Transportador toDomain(TransportadorEntity entity) {

                List<Email> emails = (entity.getEmails().size() > 0 && entity.getEmails() != null)
                                ? entity.getEmails().stream().map(EmailMapper::toDomain).collect(Collectors.toList())
                                : List.of();

                List<Cnpj> cnpjs = (entity.getCnpjs().size() > 0 && entity.getCnpjs() != null)
                                ? entity.getCnpjs().stream().map(CnpjMapper::toDomain).collect(Collectors.toList())
                                : List.of();

                return new Transportador(entity.getId(),
                                entity.getRazaoSocial(),
                                entity.getRaizCnpj(),
                                entity.getCodigoSap(),
                                entity.getCodigoLn(),
                                emails,
                                cnpjs);
        }

        public TransportadorEntity toEntity(Transportador transportador) {

                List<EmailEntity> emails = (transportador.getEmail().size() > 0 && transportador.getEmail() != null)
                                ? transportador.getEmail().stream().map(EmailMapper::toEntity)
                                                .collect(Collectors.toList())
                                : List.of();

                List<CnpjEntity> cnpjs = (transportador.getCnpj().size() > 0 && transportador.getCnpj() != null)
                                ? transportador.getCnpj().stream().map(CnpjMapper::toEntity)
                                                .collect(Collectors.toList())
                                : List.of();

                return new TransportadorEntity(
                                transportador.getRazaoSocial(),
                                transportador.getRaizCnpj(),
                                transportador.getCodigoSap(),
                                transportador.getCodigoLn(),
                                emails,
                                cnpjs);
        }

        public Transportador requestToDomain(TransportadorRequestDTO dto, long id) {

                return new Transportador(id, dto.getRazaoSocial(), dto.getRaizCnpj(), dto.getCodigoSap(),
                                dto.getCodigoLn(),
                                null, null);
        }

        public TransportadorResponseDTO toResponseDTO(Transportador transportador) {

                List<String> emaList = (transportador.getEmail() != null && (!transportador.getEmail().isEmpty()))
                                ? transportador.getEmail().stream().map(Object::toString).toList()
                                : List.of();
                List<String> cnpjList = (transportador.getCnpj() != null && (!transportador.getCnpj().isEmpty()))
                                ? transportador.getCnpj().stream().map(Object::toString).toList()
                                : List.of();

                return new TransportadorResponseDTO(transportador.getId(),
                                transportador.getRazaoSocial(),
                                transportador.getRaizCnpj(),
                                transportador.getCodigoSap(),
                                transportador.getCodigoLn(),
                                emaList,
                                cnpjList);
        }

        public Transportador dtoToDomain(TransportadorDTO dto) {
                return new Transportador(dto.razaoSocial(), dto.raizCnpj(), dto.codigoSap(),
                                dto.codigoLn(),
                                null, null);
        }
}
