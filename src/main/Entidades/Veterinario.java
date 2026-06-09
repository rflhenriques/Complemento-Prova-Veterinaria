package main.Entidades;

public class Veterinario implements IAtendimentoObserver {
    private String nome;
    private boolean foiAvisado = false;

    public Veterinario(String nome) {
        this.nome = nome;
    }

    @Override
    public void atualizarAviso(Atendimento atendimento, String estadoAtual) {
        if (estadoAtual.equals("Cancelado")) {
            System.out.println("Veterinário " + this.nome + " avisado: O atendimento foi CANCELADO.");
            this.foiAvisado = true;
        }
    }

    public boolean isFoiAvisado() { return foiAvisado; }
}