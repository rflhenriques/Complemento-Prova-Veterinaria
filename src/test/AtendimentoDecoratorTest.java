package test;

import main.Entidades.*;
import main.AtendimentoExtras.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AtendimentoDecoratorTest {

    @Test
    public void deveCalcularValorFinalComTodasAsRegrasAplicadas() {
        Animal pet = new Animal("Bidu");
        ServicoVeterinario consulta = new ServicoVeterinario("Consulta", 100.0);
        IAtendimento atendimentoBase = new Atendimento(pet, consulta);

        IAtendimento comBanho = new Banho(atendimentoBase);
        IAtendimento comTaxa = new TaxaDomiciliar(comBanho);
        IAtendimento comDesconto = new DescontoAdotado(comTaxa);

        assertEquals(162.0, comDesconto.getValor(), 0.01);

        String descricaoEsperada = "Consulta + Banho + Taxa Domiciliar (Desconto de Animal Adotado)";

        assertEquals(descricaoEsperada, comDesconto.getDescricao());
    }

    @Test
    public void deveCalcularApenasComBanho() {
        Animal pet = new Animal("Luna");
        ServicoVeterinario vacina = new ServicoVeterinario("Vacina", 80.0);
        IAtendimento atendimento = new Atendimento(pet, vacina);

        IAtendimento comBanho = new Banho(atendimento);

        assertEquals(130.0, comBanho.getValor(), 0.01);
        assertEquals("Vacina + Banho", comBanho.getDescricao());
    }
}