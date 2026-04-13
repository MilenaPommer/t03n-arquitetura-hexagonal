package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fag.lucasmartins.arquitetura_software.application.services.PessoaService;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto.PessoaDTO;

@RestController
@RequestMapping("/pessoas")
public class PessoaControllerAdapter {

    private final PessoaService pessoaService;

    public PessoaControllerAdapter(PessoaService pessoaService) {
        this.pessoaService = pessoaService;
    }

    @PostMapping
    public ResponseEntity<PessoaDTO> cadastrar(@RequestBody PessoaDTO dto) {
        // Converte DTO para BO (As regras de negócio vão estourar aqui se os dados forem inválidos!)
        PessoaBO bo = new PessoaBO(
                null,
                dto.getNomeCompleto(),
                dto.getCpf(),
                dto.getDataNascimento(),
                dto.getEmail(),
                dto.getTelefone()
        );

        // Orquestra pelo service
        PessoaBO pessoaSalva = pessoaService.cadastrar(bo);

        // Converte o BO de volta para DTO para mostrar na tela do Postman
        PessoaDTO responseDto = new PessoaDTO();
        responseDto.setId(pessoaSalva.getId());
        responseDto.setNomeCompleto(pessoaSalva.getNomeCompleto());
        responseDto.setCpf(pessoaSalva.getCpf());
        responseDto.setDataNascimento(pessoaSalva.getDataNascimento());
        responseDto.setEmail(pessoaSalva.getEmail());
        responseDto.setTelefone(pessoaSalva.getTelefone());

        return ResponseEntity.ok(responseDto);
    }
}