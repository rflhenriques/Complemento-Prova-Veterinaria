package main.Entidades;

public class Recepcao implements IAtendimentoObserver {
    private boolean foiAvisado = false;

    @Override
    public void atualizarAviso(Atendimento atendimento, String estadoAtual) {
        if (estadoAtual.equals("Finalizado")) {
            System.out.println("Recepção avisada: main.Entidades.Atendimento FINALIZADO. Preparar cobrança de R$ " + atendimento.getValor());
            this.foiAvisado = true;
        }
    }

    public boolean isFoiAvisado() { return foiAvisado; }
}