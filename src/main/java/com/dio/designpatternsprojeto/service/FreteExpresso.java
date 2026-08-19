package com.dio.designpatternsprojeto.service;

public class FreteExpresso implements FreteStrategy {
    @Override
    public Double calcular(Double valorPedido) {
        return 20.0;
    }
}