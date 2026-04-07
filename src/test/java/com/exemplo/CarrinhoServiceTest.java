package com.exemplo;

import com.exemplo.service.CarrinhoService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CarrinhoServiceTest {

    @Test
    void deveAdicionarItem() {
        CarrinhoService carrinho = new CarrinhoService();
        carrinho.adicionarItem("Produto", 10, 1);

        assertEquals(1, carrinho.quantidadeItens());
    }

    @Test
    void deveCalcularTotalCorretamente() {
        CarrinhoService carrinho = new CarrinhoService();
        carrinho.adicionarItem("Produto", 10, 2);

        assertEquals(20, carrinho.calcularTotal());
    }

    @Test
    void deveAplicarDesconto() {
        CarrinhoService carrinho = new CarrinhoService();
        carrinho.adicionarItem("Produto", 100, 1);

        assertEquals(90, carrinho.aplicarDesconto(10));
    }

    @Test
    void deveRetornarZeroCarrinhoVazio() {
        CarrinhoService carrinho = new CarrinhoService();

        assertEquals(0, carrinho.calcularTotal());
    }

    @Test
    void naoDeveAceitarPrecoNegativo() {
        CarrinhoService carrinho = new CarrinhoService();

        assertThrows(IllegalArgumentException.class, () -> {
            carrinho.adicionarItem("Produto", -10, 1);
        });
    }

    @Test
    void naoDeveAceitarDescontoInvalido() {
        CarrinhoService carrinho = new CarrinhoService();
        carrinho.adicionarItem("Produto", 100, 1);

        assertThrows(IllegalArgumentException.class, () -> {
            carrinho.aplicarDesconto(150);
        });
    }
}
