package com.project.model;

import java.time.LocalDateTime;

public class Sale {
    private Product product;
    private int quantidadeVendida;
    private double valorTotal;
    private LocalDateTime date;

    public Sale(Product product, int quantidadeVendida) {
        this.product = product;
        this.quantidadeVendida = quantidadeVendida;
        this.valorTotal = product.getValor() * quantidadeVendida;
        this.date = LocalDateTime.now();
    }

    public double getValorTotal() { return valorTotal; }

    public String getResumo() {
        return "Venda: " + product.getNome() + " | Qtd: " + quantidadeVendida + " | Total: " + valorTotal + " | Horário: " + date;
    }

}