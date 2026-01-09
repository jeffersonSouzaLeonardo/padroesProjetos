package com.br.composite;

import java.math.BigDecimal;

public class Main {
    static void main() {
        Precificacao produto1 = new Produto("Memoria 32", BigDecimal.valueOf(220,00));
        Precificacao produto2 = new Produto("Hd SSd", BigDecimal.valueOf(600,00));
        Precificacao produto3 = new Produto("Processador", BigDecimal.valueOf(1000,00));
        Precificacao produto4 = new Produto("camera", BigDecimal.valueOf(440,50));
        Precificacao produto5 = new Produto("placa de video", BigDecimal.valueOf(1400,00));

        Combo combo1 = new Combo();
        combo1.setDescricao("Combo1");
        combo1.setItens(produto1);
        combo1.setItens(produto2);

        Combo combo2 = new Combo();
        combo2.setDescricao("Combo2");
        combo2.setItens(produto3);
        combo2.setItens(produto4);
        combo2.setItens(produto5);

        System.out.println("INICIANDO LISTA DE VENDAS");
        imprimirNota(produto1);
        imprimirNota(combo1);
        imprimirNota(combo2);
    }

    private static void imprimirNota(Precificacao produto){
        System.out.println(produto.getDescricao() +  "  R$: " + produto.getPreco() );
    }
}
