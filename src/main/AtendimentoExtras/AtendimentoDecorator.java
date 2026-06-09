package main.AtendimentoExtras;

public abstract class AtendimentoDecorator implements IAtendimento {
    private IAtendimento atendimentoWrapper;

    public AtendimentoDecorator(IAtendimento atendimentoWrapper) {
        this.atendimentoWrapper = atendimentoWrapper;
    }

    @Override
    public double getValor() {
        return atendimentoWrapper.getValor();
    }

    @Override
    public String getDescricao() {
        return atendimentoWrapper.getDescricao();
    }
}