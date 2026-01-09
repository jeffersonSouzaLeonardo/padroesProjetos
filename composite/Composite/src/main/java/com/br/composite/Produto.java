package com.br.composite;

import java.math.BigDecimal;

public class Produto implements Precificacao{

    private String descricao;
    private BigDecimal preco;

    public Produto(String descricao, BigDecimal preco){
        this.descricao = descricao;
        this.preco = preco;
    }

    @Override
    public BigDecimal getPreco() {
        return preco;
    }

    public String getDescricao(){ return this.descricao; }
}
