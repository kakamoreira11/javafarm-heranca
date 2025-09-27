package br.com.joaocarloslima;

import br.com.joaocarloslima.model.Produto;
import java.util.Objects;

public class Terreno {
    private Produto produto;
    private int x;
    private int y;

    public Terreno(int x, int y) {
        this.x = x;
        this.y = y;
        this.produto = null;
    }

    public void plantar(Produto produto) {
        if (!estaOcupado()) {
            this.produto = produto;
        }
    }

    public void colher(Celeiro celeiro) {
        if (produto != null && produto.podeColher()) {
            switch (produto.getNome().toLowerCase()) {
                case "batata":
                    celeiro.armazenarBatata();
                    break;
                case "cenoura":
                    celeiro.armazenarCenoura();
                    break;
                case "morango":
                    celeiro.armazenarMorango();
                    break;
            }
            produto = null;
        }
    }

    public boolean estaOcupado() {
        return produto != null;
    }

    public void crescerProdutos() {
        if (produto != null) {
            produto.crescer();
        }
    }

    public Produto getProduto() { return produto; }
    public int getX() { return x; }
    public int getY() { return y; }

    public br.com.joaocarloslima.model.Batata getBatata() { 
        return (produto instanceof br.com.joaocarloslima.model.Batata) ? 
                (br.com.joaocarloslima.model.Batata) produto : null; 
    }
    
    public br.com.joaocarloslima.model.Cenoura getCenoura() { 
        return (produto instanceof br.com.joaocarloslima.model.Cenoura) ? 
                (br.com.joaocarloslima.model.Cenoura) produto : null; 
    }
    
    public br.com.joaocarloslima.model.Morango getMorango() { 
        return (produto instanceof br.com.joaocarloslima.model.Morango) ? 
                (br.com.joaocarloslima.model.Morango) produto : null; 
    }

    public String getImagemProduto() {
        return produto != null ? produto.getImagem() : null;
    }

    public boolean podeColher() {
        return produto != null && produto.podeColher();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Terreno terreno = (Terreno) o;
        return x == terreno.x && y == terreno.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}