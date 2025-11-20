package com.prueba.demo.mapper;

import com.prueba.demo.dto.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PedidoMapper {

    @Mapping(target = "request.pedido", source = "numPedido")
    @Mapping(target = "request.cantidad", source = "cantidadPedido")
    @Mapping(target = "request.ean", source = "codigoEAN")
    @Mapping(target = "request.producto", source = "nombreProducto")
    @Mapping(target = "request.cedula", source = "numDocumento")
    @Mapping(target = "request.direccion", source = "direccion")
    EnvioPedidoAcme jsonToXml(PedidoRequest json);

    @Mapping(target = "codigoEnvio", source = "response.codigo")
    @Mapping(target = "estado", source = "response.mensaje")
    PedidoResponse xmlToJson(EnvioPedidoAcmeResponse xml);
}
