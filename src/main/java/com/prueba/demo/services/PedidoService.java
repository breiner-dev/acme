package com.prueba.demo.services;

import com.prueba.demo.dto.*;
import com.prueba.demo.mapper.PedidoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoMapper mapper;
    private final WebClient mockyWebClient;

    public Mono<PedidoResponse> enviarPedido(PedidoRequest req) {

        EnvioPedidoAcme xml = mapper.jsonToXml(req);

        return mockyWebClient.post()
                .uri("v3/19217075-6d4e-4818-98bc-416d1feb7b84")
                .contentType(MediaType.APPLICATION_XML)
                .accept(MediaType.APPLICATION_XML)
                .bodyValue(xml)
                .retrieve()
                .bodyToMono(EnvioPedidoAcmeResponse.class)
                .map(mapper::xmlToJson);
    }

}
