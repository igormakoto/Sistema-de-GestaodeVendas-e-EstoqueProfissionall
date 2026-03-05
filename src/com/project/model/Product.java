package com.project.model;

public abstract class Product {
    private double valor;
    private int quantidade;
    private String nome;
    private Category category;

    public Product(double valor, int quantidade, String nome, Category category){
        this.valor=(valor < 0) ? 0 : valor;
        this.quantidade=(quantidade < 0) ? 0 : quantidade;
        this.nome=nome;
        this.category=category;
    }
    public void reduzirEstoque(int qtdVendida) {
        if (qtdVendida>0 && qtdVendida<this.quantidade) {
            this.quantidade -= qtdVendida;
        }
    }

    public String getNome() { return nome; }
    public double getValor() { return valor; }
    public int getQuantidade() { return quantidade; }
    public Category getCategory() { return category; }
}
