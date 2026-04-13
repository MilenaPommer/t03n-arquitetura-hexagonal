package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.repository;

import org.springframework.stereotype.Component;

import com.fag.lucasmartins.arquitetura_software.application.ports.out.persistence.h2.PessoaRepositoryPort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.entity.PessoaEntity;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.jpa.PessoaJpaRepository;

@Component
public class PessoaRepositoryAdapter implements PessoaRepositoryPort {

    private final PessoaJpaRepository jpaRepository;

    public PessoaRepositoryAdapter(PessoaJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public PessoaBO salvar(PessoaBO pessoa) {
        PessoaEntity entity = new PessoaEntity();
        entity.setId(pessoa.getId());
        entity.setNomeCompleto(pessoa.getNomeCompleto());
        entity.setCpf(pessoa.getCpf());
        entity.setDataNascimento(pessoa.getDataNascimento());
        entity.setEmail(pessoa.getEmail());
        entity.setTelefone(pessoa.getTelefone());

        PessoaEntity savedEntity = jpaRepository.save(entity);

        return new PessoaBO(
                savedEntity.getId(),
                savedEntity.getNomeCompleto(),
                savedEntity.getCpf(),
                savedEntity.getDataNascimento(),
                savedEntity.getEmail(),
                savedEntity.getTelefone()
        );
    }
}