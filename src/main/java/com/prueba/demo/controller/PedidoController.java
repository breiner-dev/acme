package com.prueba.demo.controller;

import com.prueba.demo.dto.EnviarPedidoJson;
import com.prueba.demo.dto.PedidoResponse;
import com.prueba.demo.services.PedidoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService service;

    @PostMapping("/enviar")
    public Mono<PedidoResponse> enviar(@RequestBody EnviarPedidoJson wrapper) {
        return service.enviarPedido(wrapper.getEnviarPedido());
    }
}
