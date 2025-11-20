package com.prueba.demo.dto;

import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;

@Data
@XmlRootElement(name = "EnvioPedidoRequest")
public class PedidoSoapRequest {
    private String pedido;
    private String cantidad;
    private String ean;
    private String producto;
    private String cedula;
    private String direccion;
}
