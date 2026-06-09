package main.AtendimentoExtras;

public class TaxaDomiciliar extends AtendimentoDecorator {
    public TaxaDomiciliar(IAtendimento atendimento) {
        super(atendimento);
    }
    @Override
    public double getValor() {
        return super.getValor() + 30.00;
    }
    @Override
    public String getDescricao() {
        return super.getDescricao() + " + Taxa Domiciliar";
    }
}