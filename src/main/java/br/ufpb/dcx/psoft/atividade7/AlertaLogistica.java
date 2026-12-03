package br.ufpb.dcx.psoft.atividade7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AlertaLogistica implements AlertaProduto {
    private String regiao;
    private final List<Produto> produtosDisponiveis = new ArrayList<>();

    public AlertaLogistica() {}

    public AlertaLogistica(String regiao) {
        this.regiao = regiao;
    }

    public String getRegiao() { return regiao; }
    public void setRegiao(String regiao) { this.regiao = regiao; }

    @Override
    public void atualizar(Produto produto) {
        if (produto == null) return;
        if (produto.isDisponivel()) {
            if (!produtosDisponiveis.contains(produto)) produtosDisponiveis.add(produto);
        } else {
            produtosDisponiveis.remove(produto);
        }
    }

    public List<Produto> getProdutosDisponiveis() {
        return Collections.unmodifiableList(produtosDisponiveis);
    }
}
