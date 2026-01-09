package com.br.composite;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Combo implements Precificacao{

    private String descricao;
    private List<Precificacao> itens = new ArrayList<>();

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public List<Precificacao> getItens() {
        return itens;
    }

    public void setItens(Precificacao item) {
        this.itens.add(item);
    }

    @Override
    public BigDecimal getPreco() {
        return itens.stream()
                .map(Precificacao::getPreco)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
