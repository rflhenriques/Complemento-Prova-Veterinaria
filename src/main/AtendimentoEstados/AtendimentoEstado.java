package main.AtendimentoEstados;

import main.Entidades.Atendimento;

public abstract class AtendimentoEstado {
    public abstract String getNomeEstado();

    public boolean agendar(Atendimento atendimento) { return false; }
    public boolean iniciarAtendimento(Atendimento atendimento) { return false; }
    public boolean finalizar(Atendimento atendimento) { return false; }
    public boolean cancelar(Atendimento atendimento) { return false; }
}