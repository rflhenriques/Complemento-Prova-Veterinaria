package main.AtendimentoEstados;

import main.Entidades.Atendimento;

public class AtendimentoEstadoEmAtendimento extends AtendimentoEstado {
    @Override
    public String getNomeEstado() { return "Em Atendimento"; }

    @Override
    public boolean finalizar(Atendimento atendimento) {
        atendimento.setEstado(new AtendimentoEstadoFinalizado());
        return true;
    }

    @Override
    public boolean cancelar(Atendimento atendimento) {
        atendimento.setEstado(new AtendimentoEstadoCancelado());
        return true;
    }
}