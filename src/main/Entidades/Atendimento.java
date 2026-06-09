package main.Entidades;

import main.AtendimentoExtras.*;
import main.AtendimentoEstados.*;
import java.util.ArrayList;
import java.util.List;

public class Atendimento implements IAtendimento {
    private AtendimentoEstado estado;
    private Animal animal;
    private ServicoVeterinario servicoBase;

    private List<IAtendimentoObserver> interessados = new ArrayList<>();

    public Atendimento(Animal animal, ServicoVeterinario servicoBase) {
        this.animal = animal;
        this.servicoBase = servicoBase;
        this.estado = new AtendimentoEstadoAgendado();
    }

    public void adicionarInteressado(IAtendimentoObserver interessado) {
        this.interessados.add(interessado);
    }

    private void notificarInteressados() {
        for (IAtendimentoObserver interessado : interessados) {
            interessado.atualizarAviso(this, estado.getNomeEstado());
        }
    }

    public void setEstado(AtendimentoEstado estado) {
        this.estado = estado;
        notificarInteressados();
    }

    public boolean iniciarAtendimento() { return estado.iniciarAtendimento(this); }
    public boolean finalizar() { return estado.finalizar(this); }
    public boolean cancelar() { return estado.cancelar(this); }

    @Override
    public double getValor() {
        return servicoBase.getPrecoBase();
    }

    @Override
    public String getDescricao() {
        return servicoBase.getNomeServico();
    }

    public AtendimentoEstado getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return "main.Entidades.Atendimento{" +
                "animal=" + animal.getNome() +
                ", estado=" + estado.getNomeEstado() +
                '}';
    }
}