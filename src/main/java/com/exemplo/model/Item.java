package com.exemplo.model;

public class Item {
    private String nome;
    private double preco;
    private int quantidade;

    public Item(String nome, double preco, int quantidade) {
        if (preco < 0 || quantidade <= 0) {
            throw new IllegalArgumentException("Valores inválidos");
        }
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public double getTotal() {
        return preco * quantidade;
    }

    public String getNome() {
        return nome;
    }
}
