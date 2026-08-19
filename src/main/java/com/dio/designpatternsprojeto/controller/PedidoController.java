package com.dio.designpatternsprojeto.controller;

import com.dio.designpatternsprojeto.model.Pedido;
import com.dio.designpatternsprojeto.service.PedidoFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoFacade pedidoFacade;

    @PostMapping
    public ResponseEntity<Pedido> criar(@RequestBody Pedido pedido, @RequestParam String tipoFrete) {
        Pedido novoPedido = pedidoFacade.realizarPedido(pedido, tipoFrete);
        return ResponseEntity.ok(novoPedido);
    }
}