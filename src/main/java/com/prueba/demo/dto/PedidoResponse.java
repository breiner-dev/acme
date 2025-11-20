package com.prueba.demo.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PedidoResponse {
    private String codigoEnvio;
    private String estado;
}