package com.fag.lucasmartins.arquitetura_software.application.services;

import org.springframework.stereotype.Service;

import com.fag.lucasmartins.arquitetura_software.application.ports.out.persistence.h2.PessoaRepositoryPort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;

@Service
public class PessoaService {

    private final PessoaRepositoryPort repositoryPort;

    public PessoaService(PessoaRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    public PessoaBO cadastrar(PessoaBO pessoaBO) {
        return repositoryPort.salvar(pessoaBO);
    }
}