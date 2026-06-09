package main.Entidades;

public class ServicoVeterinario {
    private String nomeServico;
    private double precoBase;

    public ServicoVeterinario(String nomeServico, double precoBase) {
        this.nomeServico = nomeServico;
        this.precoBase = precoBase;
    }

    public String getNomeServico() { return nomeServico; }
    public double getPrecoBase() { return precoBase; }
}