package main.Entidades;

public class Tutor implements IAtendimentoObserver {
    private String nome;
    private Animal animal;
    private boolean foiAvisado = false;

    public Tutor(String nome, Animal animal) {
        this.nome = nome;
        this.animal = animal;
    }

    @Override
    public void atualizarAviso(Atendimento atendimento, String estadoAtual) {
        if (estadoAtual.equals("Em Atendimento")) {
            System.out.println("Tutor " + this.nome + " avisado: O atendimento do pet " + this.animal.getNome() + " foi INICIADO.");
            this.foiAvisado = true;
        }
    }

    public boolean isFoiAvisado() { return foiAvisado; }
}