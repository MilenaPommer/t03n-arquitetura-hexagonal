package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedidoEstoque.listener;

import org.springframework.stereotype.Component;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.service.PedidoServicePort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedidoEstoque.dto.PedidoDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedidoEstoque.mapper.PedidoMapper;

import io.awspring.cloud.sqs.annotation.SqsListener;
      
@Component

public class SqsPedidoAdapter {

    private final PedidoServicePort pedidoServicePort;

    public SqsPedidoAdapter(PedidoServicePort pedidoServicePort) {
        this.pedidoServicePort = pedidoServicePort;
    }

    @SqsListener("${queue.order-events}")
    public void listen(PedidoDTO dto) {
        System.out.println("Mensagem recebida: " + dto.getCustomerId());

       PedidoBO pedidoBO = PedidoMapper.toBO(dto);

       pedidoServicePort.criarPedido(pedidoBO);

        System.out.println("Mensagem consumida com sucesso.");
    };

};