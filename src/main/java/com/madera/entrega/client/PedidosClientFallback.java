package com.madera.entrega.client;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class PedidosClientFallback implements PedidosClient {

    @Override
    public void actualizarEstadoPedido(Long id, String nuevoEstado) {
        log.warn("ms-pedidos no disponible. No se pudo actualizar estado del pedido #{} a {}", id, nuevoEstado);
    }
}
