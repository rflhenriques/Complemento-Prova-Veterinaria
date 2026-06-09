package main.Entidades;

public interface IAtendimentoObserver {
    void atualizarAviso(Atendimento atendimento, String estadoAtual);
}