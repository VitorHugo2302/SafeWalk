package br.safewalk.service;

import br.safewalk.domain.IndiceSeguranca;
import br.safewalk.domain.Ocorrencia;
import br.safewalk.domain.Rota;
import br.safewalk.domain.TipoOcorrencia;
import br.safewalk.domain.Trecho;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CalculadoraIndiceTest {

    private final CalculadoraIndice calc = new CalculadoraIndice();

    private Rota rotaComUmTrecho(LocalTime horario) {
        Rota r = new Rota("r1", "ana", "Casa ao trabalho", horario);
        r.adicionarTrecho(new Trecho("t1", "Rua A", "Centro", 1.0));
        return r;
    }

    private Ocorrencia assaltoNoTrecho(String trechoId, LocalDate data) {
        return new Ocorrencia("o1", trechoId, TipoOcorrencia.ASSALTO, data, "", "ana");
    }

    @Test
    @DisplayName("Rota sem ocorrencias recebe score maximo e classificacao A")
    void rotaSemOcorrenciasEhClasseA() {
        Rota r = rotaComUmTrecho(LocalTime.of(12, 0));

        IndiceSeguranca indice = calc.calcular(r, List.of());

        assertEquals(100.0, indice.getScore(), 0.0001);
        assertEquals("A", indice.getClassificacao());
    }

    @Test
    @DisplayName("Rota sem distancia recebe score neutro 50 (classe C)")
    void rotaSemDistanciaRecebeScoreNeutro() {
        Rota r = new Rota("r2", "ana", "Vazia", LocalTime.of(12, 0));

        IndiceSeguranca indice = calc.calcular(r, List.of());

        assertEquals(50.0, indice.getScore(), 0.0001);
        assertEquals("C", indice.getClassificacao());
    }

    @Test
    @DisplayName("Assalto recente derruba o score da rota diurna")
    void assaltoRecenteDerrubaScore() {
        Rota r = rotaComUmTrecho(LocalTime.of(12, 0));
        Ocorrencia o = assaltoNoTrecho("t1", LocalDate.now());

        IndiceSeguranca indice = calc.calcular(r, List.of(o));

        assertEquals(60.0, indice.getScore(), 0.0001);
        assertEquals("C", indice.getClassificacao());
    }

    @Test
    @DisplayName("Ocorrencia antiga pesa menos que ocorrencia recente")
    void decaimentoTemporalReduzOPeso() {
        Rota r = rotaComUmTrecho(LocalTime.of(12, 0));
        Ocorrencia recente = assaltoNoTrecho("t1", LocalDate.now());
        Ocorrencia antiga = assaltoNoTrecho("t1", LocalDate.now().minusDays(730));

        double scoreRecente = calc.calcular(r, List.of(recente)).getScore();
        double scoreAntiga = calc.calcular(r, List.of(antiga)).getScore();

        assertTrue(scoreAntiga > scoreRecente);
        assertEquals(94.0, scoreAntiga, 0.0001);
    }

    @Test
    @DisplayName("Rota noturna e mais penalizada que a mesma rota diurna")
    void multiplicadorNoturnoPenalizaMais() {
        Ocorrencia o = assaltoNoTrecho("t1", LocalDate.now());
        Rota diurna = rotaComUmTrecho(LocalTime.of(12, 0));
        Rota noturna = rotaComUmTrecho(LocalTime.of(22, 0));

        double scoreDiurno = calc.calcular(diurna, List.of(o)).getScore();
        double scoreNoturno = calc.calcular(noturna, List.of(o)).getScore();

        assertTrue(scoreNoturno < scoreDiurno);
        assertEquals(48.0, scoreNoturno, 0.0001);
        assertEquals("D", calc.calcular(noturna, List.of(o)).getClassificacao());
    }
}
