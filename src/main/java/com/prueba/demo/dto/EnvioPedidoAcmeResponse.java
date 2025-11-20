package com.prueba.demo.dto;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;

@Data
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "EnvioPedidoAcmeResponse")
public class EnvioPedidoAcmeResponse {

    @XmlElement(name = "EnvioPedidoResponse")
    private EnvioPedidoResponse response;
}
