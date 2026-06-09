package test;

import main.Entidades.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AtendimentoObserverTest {

    private Atendimento atendimento;
    private Tutor tutor;
    private Veterinario veterinario;
    private Recepcao recepcao;

    @BeforeEach
    public void setUp() {
        Animal pet = new Animal("Mia");
        ServicoVeterinario servico = new ServicoVeterinario("Consulta", 100.0);
        atendimento = new Atendimento(pet, servico);

        tutor = new Tutor("João", pet);
        veterinario = new Veterinario("Dr. Marcos");
        recepcao = new Recepcao();

        atendimento.adicionarInteressado(tutor);
        atendimento.adicionarInteressado(veterinario);
        atendimento.adicionarInteressado(recepcao);
    }

    @Test
    public void deveAvisarApenasTutorQuandoIniciado() {
        atendimento.iniciarAtendimento();

        assertTrue(tutor.isFoiAvisado());
        assertFalse(veterinario.isFoiAvisado());
        assertFalse(recepcao.isFoiAvisado());
    }

    @Test
    public void deveAvisarApenasRecepcaoQuandoFinalizado() {
        atendimento.iniciarAtendimento();

        atendimento.finalizar();

        assertTrue(recepcao.isFoiAvisado());
        assertFalse(veterinario.isFoiAvisado());
    }

    @Test
    public void deveAvisarApenasVeterinarioQuandoCancelado() {
        atendimento.cancelar();

        assertTrue(veterinario.isFoiAvisado());
        assertFalse(tutor.isFoiAvisado());
        assertFalse(recepcao.isFoiAvisado());
    }
}