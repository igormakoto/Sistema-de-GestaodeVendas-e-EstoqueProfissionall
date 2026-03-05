package com.project.model;

public class PhysicalProduct extends Product{
    private double weight;
    public PhysicalProduct(double valor, int quantidade, String nome, Category category, double weight){
        super(valor, quantidade, nome, category);
        this.weight=weight;
    }
}
