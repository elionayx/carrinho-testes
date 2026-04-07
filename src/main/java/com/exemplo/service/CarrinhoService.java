package com.exemplo.service;

import com.exemplo.model.Item;

import java.util.ArrayList;
import java.util.List;

public class CarrinhoService {

    private List<Item> itens = new ArrayList<>();

    public void adicionarItem(String nome, double preco, int quantidade) {
        itens.add(new Item(nome, preco, quantidade));
    }

    public void removerItem(String nome) {
        itens.removeIf(i -> i.getNome().equals(nome));
    }

    public double calcularTotal() {
        return itens.stream()
                .mapToDouble(Item::getTotal)
                .sum();
    }

    public double aplicarDesconto(double percentual) {
        if (percentual < 0 || percentual > 100) {
            throw new IllegalArgumentException("Desconto inválido");
        }
        return calcularTotal() * (1 - percentual / 100);
    }

    public int quantidadeItens() {
        return itens.size();
    }
}