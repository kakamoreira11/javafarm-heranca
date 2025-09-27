package br.com.joaocarloslima;

public class Celeiro {
    private int capacidade;
    private int qtdeBatatas;
    private int qtdeCenouras;
    private int qtdeMorangos;

    public Celeiro(int capacidade) {
        this.capacidade = capacidade;
        this.qtdeBatatas = 5;
        this.qtdeCenouras = 3;
        this.qtdeMorangos = 1;
    }

    public Celeiro() {
        this(95);
    }

    public void armazenarBatata() {
        if (getEspacoDisponivel() < 2) {
            throw new IllegalStateException("Celeiro cheio! Não há espaço para armazenar batatas.");
        }
        qtdeBatatas += 2;
    }

    public void armazenarCenoura() {
        if (getEspacoDisponivel() < 2) {
            throw new IllegalStateException("Celeiro cheio! Não há espaço para armazenar cenouras.");
        }
        qtdeCenouras += 2;
    }

    public void armazenarMorango() {
        if (getEspacoDisponivel() < 2) {
            throw new IllegalStateException("Celeiro cheio! Não há espaço para armazenar morangos.");
        }
        qtdeMorangos += 2;
    }

    public void consumirBatata() {
        if (qtdeBatatas < 1) {
            throw new IllegalStateException("Não há batatas disponíveis para consumo.");
        }
        qtdeBatatas--;
    }

    public void consumirCenoura() {
        if (qtdeCenouras < 1) {
            throw new IllegalStateException("Não há cenouras disponíveis para consumo.");
        }
        qtdeCenouras--;
    }

    public void consumirMorango() {
        if (qtdeMorangos < 1) {
            throw new IllegalStateException("Não há morangos disponíveis para consumo.");
        }
        qtdeMorangos--;
    }

    public int getEspacoDisponivel() {
        return capacidade - getOcupacaoTotal();
    }

    private int getOcupacaoTotal() {
        return qtdeBatatas + qtdeCenouras + qtdeMorangos;
    }

    public double getOcupacao() {
        return (double) getOcupacaoTotal() / capacidade;
    }

    public boolean celeiroCheio() {
        return getEspacoDisponivel() == 0;
    }

    public int getCapacidade() { return capacidade; }
    public int getQtdeBatatas() { return qtdeBatatas; }
    public int getQtdeCenouras() { return qtdeCenouras; }
    public int getQtdeMorangos() { return qtdeMorangos; }

    public String getInfo() {
        return String.format("Celeiro: %d/%d (%.1f%%) - Batatas: %d, Cenouras: %d, Morangos: %d",
                getOcupacaoTotal(), capacidade, getOcupacao() * 100,
                qtdeBatatas, qtdeCenouras, qtdeMorangos);
    }

    public boolean temBatatas() { return qtdeBatatas > 0; }
    public boolean temCenouras() { return qtdeCenouras > 0; }
    public boolean temMorangos() { return qtdeMorangos > 0; }
}