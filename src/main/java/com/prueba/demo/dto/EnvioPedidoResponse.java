package com.prueba.demo.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import lombok.Data;

@Data
@XmlAccessorType(XmlAccessType.FIELD)
public class EnvioPedidoResponse {

    @XmlElement(name = "Codigo")
    private String codigo;

    @XmlElement(name = "Mensaje")
    private String mensaje;
}
