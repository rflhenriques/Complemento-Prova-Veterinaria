package main.AtendimentoExtras;

public class DescontoAdotado extends AtendimentoDecorator {
    public DescontoAdotado(IAtendimento atendimento) {
        super(atendimento);
    }
    @Override
    public double getValor() {
        return super.getValor() * 0.9;
    }
    @Override
    public String getDescricao() {
        return super.getDescricao() + " (Desconto de Animal Adotado)";
    }
}