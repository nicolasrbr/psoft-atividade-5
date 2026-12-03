package br.ufpb.dcx.psoft.atividade7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AgenteRecomendacao implements AlertaProduto {
    private final List<Produto> produtosRecomendados = new ArrayList<>();

    @Override
    public void atualizar(Produto produto) {
        atualizarListaRecomendados(produto);
    }

    public void atualizarListaRecomendados(Produto produto) {
        if (produto == null) return;
        if (produto.isDisponivel()) {
            if (!produtosRecomendados.contains(produto)) produtosRecomendados.add(produto);
        } else {
            produtosRecomendados.remove(produto);
        }
    }

    public List<Produto> getProdutosRecomendados() {
        return Collections.unmodifiableList(produtosRecomendados);
    }
}
