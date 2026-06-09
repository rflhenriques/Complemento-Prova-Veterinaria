package test;

import main.AtendimentoEstados.*;
import main.Entidades.Animal;
import main.Entidades.Atendimento;
import main.Entidades.ServicoVeterinario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AtendimentoEstadoTest {

    Atendimento atendimento;

    @BeforeEach
    public void setUp() {
        Animal pet = new Animal("Rex");
        ServicoVeterinario servico = new ServicoVeterinario("Consulta", 100.0);
        atendimento = new Atendimento(pet, servico);
    }

    @Test
    public void deveIniciarAtendimentoAgendado() {
        atendimento.setEstado(new AtendimentoEstadoAgendado());
        assertTrue(atendimento.iniciarAtendimento());
        assertEquals("Em Atendimento", atendimento.getEstado().getNomeEstado());
    }

    @Test
    public void deveCancelarAtendimentoAgendado() {
        atendimento.setEstado(new AtendimentoEstadoAgendado());
        assertTrue(atendimento.cancelar());
        assertEquals("Cancelado", atendimento.getEstado().getNomeEstado());
    }

    @Test
    public void naoDeveFinalizarAtendimentoAgendado() {
        atendimento.setEstado(new AtendimentoEstadoAgendado());
        assertFalse(atendimento.finalizar());
    }

    @Test
    public void deveFinalizarAtendimentoEmAtendimento() {
        atendimento.setEstado(new AtendimentoEstadoEmAtendimento());
        assertTrue(atendimento.finalizar());
        assertEquals("Finalizado", atendimento.getEstado().getNomeEstado());
    }

    @Test
    public void deveCancelarAtendimentoEmAtendimento() {
        atendimento.setEstado(new AtendimentoEstadoEmAtendimento());
        assertTrue(atendimento.cancelar());
        assertEquals("Cancelado", atendimento.getEstado().getNomeEstado());
    }

    @Test
    public void naoDeveIniciarAtendimentoEmAtendimento() {
        atendimento.setEstado(new AtendimentoEstadoEmAtendimento());
        assertFalse(atendimento.iniciarAtendimento());
    }

    @Test
    public void naoDeveIniciarAtendimentoFinalizado() {
        atendimento.setEstado(new AtendimentoEstadoFinalizado());
        assertFalse(atendimento.iniciarAtendimento());
    }

    @Test
    public void naoDeveCancelarAtendimentoFinalizado() {
        atendimento.setEstado(new AtendimentoEstadoFinalizado());
        assertFalse(atendimento.cancelar());
    }

    @Test
    public void naoDeveFinalizarAtendimentoFinalizado() {
        atendimento.setEstado(new AtendimentoEstadoFinalizado());
        assertFalse(atendimento.finalizar());
    }

    @Test
    public void naoDeveIniciarAtendimentoCancelado() {
        atendimento.setEstado(new AtendimentoEstadoCancelado());
        assertFalse(atendimento.iniciarAtendimento());
    }

    @Test
    public void naoDeveCancelarAtendimentoCancelado() {
        atendimento.setEstado(new AtendimentoEstadoCancelado());
        assertFalse(atendimento.cancelar());
    }

    @Test
    public void naoDeveFinalizarAtendimentoCancelado() {
        atendimento.setEstado(new AtendimentoEstadoCancelado());
        assertFalse(atendimento.finalizar());
    }
}