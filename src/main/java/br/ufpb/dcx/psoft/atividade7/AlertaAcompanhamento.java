package br.ufpb.dcx.psoft.atividade7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AlertaAcompanhamento implements AlertaProduto {
    private String codigo;
    private Usuario usuario;
    private Produto produto;
    private final List<Produto> produtosAtualizados = new ArrayList<>();

    public AlertaAcompanhamento() {}

    public AlertaAcompanhamento(String codigo, Usuario usuario) {
        this.codigo = codigo;
        this.usuario = usuario;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public Produto getProduto() { return produto; }

    public void acompanhar(Produto produto) {
        if (this.produto != null) this.produto.removerAlerta(this);
        this.produto = produto;
        if (produto != null) produto.adicionarAlerta(this);
    }

    @Override
    public void atualizar(Produto produto) {
        if (produto != null) produtosAtualizados.add(produto);
    }

    public List<Produto> getProdutosAtualizados() {
        return Collections.unmodifiableList(produtosAtualizados);
    }
}
