package main.AtendimentoExtras;

public class Banho extends AtendimentoDecorator {
    public Banho(IAtendimento atendimento) {
        super(atendimento);
    }
    @Override
    public double getValor() {
        return super.getValor() + 50.00;
    }
    @Override
    public String getDescricao() {
        return super.getDescricao() + " + Banho";
    }
}