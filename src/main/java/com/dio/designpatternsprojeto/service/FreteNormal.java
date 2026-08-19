package com.dio.designpatternsprojeto.service;

public class FreteNormal implements FreteStrategy {
    @Override
    public Double calcular(Double valorPedido) {
        return 10.0;
    }
}