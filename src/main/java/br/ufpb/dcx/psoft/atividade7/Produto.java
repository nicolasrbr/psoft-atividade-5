package br.ufpb.dcx.psoft.atividade7;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public class Produto {
    private final Set<AlertaProduto> alertas = new LinkedHashSet<>();
    private String codigo;
    private String nome;
    private String descricao;
    private String categoria;
    private String link;
    private double preco;
    private boolean disponivel;
    private boolean promocao;
    private double precoPromocional;
    private String codigoPromocional;

    public Produto(String codigo, String nome, String descricao, String categoria,
                   String link, double preco) {
        this.codigo = codigo;
        this.nome = nome;
        this.descricao = descricao;
        this.categoria = categoria;
        this.link = link;
        setPreco(preco);
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) {
        if (Objects.equals(this.codigo, codigo)) return;
        this.codigo = codigo;
        notificarAlertas();
    }
    public String getNome() { return nome; }
    public void setNome(String nome) {
        if (Objects.equals(this.nome, nome)) return;
        this.nome = nome;
        notificarAlertas();
    }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) {
        if (Objects.equals(this.descricao, descricao)) return;
        this.descricao = descricao;
        notificarAlertas();
    }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) {
        if (Objects.equals(this.categoria, categoria)) return;
        this.categoria = categoria;
        notificarAlertas();
    }
    public String getLink() { return link; }
    public void setLink(String link) {
        if (Objects.equals(this.link, link)) return;
        this.link = link;
        notificarAlertas();
    }
    public double getPreco() { return preco; }

    public void setPreco(double preco) {
        if (preco < 0) throw new IllegalArgumentException("Preço não pode ser negativo");
        if (Double.compare(this.preco, preco) == 0) return;
        this.preco = preco;
        notificarAlertas();
    }

    public boolean isDisponivel() { return disponivel; }

    public void setDisponivel(boolean disponivel) {
        if (this.disponivel == disponivel) return;
        this.disponivel = disponivel;
        notificarAlertas();
    }

    public boolean isPromocao() { return promocao; }

    public void setPromocao(boolean promocao) {
        if (this.promocao == promocao) return;
        this.promocao = promocao;
        notificarAlertas();
    }

    public double getPrecoPromocional() { return precoPromocional; }

    public void setPrecoPromocional(double precoPromocional) {
        if (precoPromocional < 0) throw new IllegalArgumentException("Preço promocional não pode ser negativo");
        if (Double.compare(this.precoPromocional, precoPromocional) == 0) return;
        this.precoPromocional = precoPromocional;
        notificarAlertas();
    }

    public String getCodigoPromocional() { return codigoPromocional; }

    public void setCodigoPromocional(String codigoPromocional) {
        if (Objects.equals(this.codigoPromocional, codigoPromocional)) return;
        this.codigoPromocional = codigoPromocional;
        notificarAlertas();
    }

    public void adicionarAlerta(AlertaProduto alerta) {
        if (alerta != null) alertas.add(alerta);
    }

    public void removerAlerta(AlertaProduto alerta) {
        alertas.remove(alerta);
    }

    public void notificarAlertas() {
        for (AlertaProduto alerta : alertas) alerta.atualizar(this);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Produto produto)) return false;
        return Objects.equals(codigo, produto.codigo);
    }

    @Override
    public int hashCode() { return Objects.hash(codigo); }
}
