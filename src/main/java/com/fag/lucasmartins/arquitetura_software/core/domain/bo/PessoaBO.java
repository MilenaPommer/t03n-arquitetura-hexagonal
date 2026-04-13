package com.fag.lucasmartins.arquitetura_software.core.domain.bo;

import java.time.LocalDate;
import java.time.Period;
import java.util.UUID;

import com.fag.lucasmartins.arquitetura_software.core.domain.exceptions.DomainException;

public class PessoaBO {

    private UUID id;
    private String nomeCompleto;
    private String cpf;
    private LocalDate dataNascimento;
    private String email;
    private String telefone;

    public PessoaBO(UUID id, String nomeCompleto, String cpf, LocalDate dataNascimento, String email, String telefone) {
        this.id = id != null ? id : UUID.randomUUID();
        this.nomeCompleto = nomeCompleto;

        validarCpf(cpf);
        this.cpf = cpf;

        validarMaioridade(dataNascimento);
        this.dataNascimento = dataNascimento;

        validarEmail(email);
        this.email = email;

        validarTelefone(telefone);
        this.telefone = telefone;
    }

    private void validarMaioridade(LocalDate dataNascimento) {
        if (dataNascimento == null) throw new DomainException("Data de nascimento é obrigatória.");
        int idade = Period.between(dataNascimento, LocalDate.now()).getYears();
        if (idade < 18) {
            throw new DomainException("O cliente deve ter no mínimo 18 anos.");
        }
    }

    private void validarCpf(String cpf) {
        if (cpf == null || cpf.length() != 11) {
            throw new DomainException("O CPF é obrigatório e deve conter exatos 11 caracteres.");
        }
    }

    private void validarEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new DomainException("O e-mail é obrigatório e deve conter '@'.");
        }
    }

    private void validarTelefone(String telefone) {
        if (telefone == null || telefone.length() != 11) {
            throw new DomainException("O telefone deve possuir exatos 11 caracteres.");
        }
    }

    public UUID getId() { return id; }
    public String getNomeCompleto() { return nomeCompleto; }
    public String getCpf() { return cpf; }
    public LocalDate getDataNascimento() { return dataNascimento; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }
}