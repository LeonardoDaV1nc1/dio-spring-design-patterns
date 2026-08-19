package com.dio.designpatternsprojeto.service;

import com.dio.designpatternsprojeto.model.Pedido;
import com.dio.designpatternsprojeto.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PedidoFacade {

    @Autowired
    private PedidoRepository pedidoRepository;

    public Pedido realizarPedido(Pedido pedido, String tipoFrete) {
        FreteStrategy frete;
        if ("expresso".equalsIgnoreCase(tipoFrete)) {
            frete = new FreteExpresso();
        } else {
            frete = new FreteNormal();
        }

        Double valorFrete = frete.calcular(pedido.getValor());
        pedido.setValorTotal(pedido.getValor() + valorFrete);

        return pedidoRepository.save(pedido);
    }
}
