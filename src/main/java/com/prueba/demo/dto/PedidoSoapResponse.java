package com.prueba.demo.dto;

import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;

@Data
@XmlRootElement(name = "EnvioPedidoResponse")
public class PedidoSoapResponse {
    private String codigo;
    private String mensaje;
}
