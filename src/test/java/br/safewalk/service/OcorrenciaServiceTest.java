package br.safewalk.service;

import br.safewalk.domain.Ocorrencia;
import br.safewalk.domain.Periodo;
import br.safewalk.domain.PerfilUsuario;
import br.safewalk.domain.TipoOcorrencia;
import br.safewalk.domain.Usuario;
import br.safewalk.support.RepositorioOcorrenciaMemoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OcorrenciaServiceTest {

    private OcorrenciaService ocorrencias;
    private Usuario ana;

    @BeforeEach
    void setUp() {
        ocorrencias = new OcorrenciaService(new RepositorioOcorrenciaMemoria());
        ana = new Usuario("ana", "h", "Ana", PerfilUsuario.COMUM);
    }

    @Test
    @DisplayName("Registrar ocorrencia com data no futuro e recusado")
    void dataNoFuturoFalha() {
        LocalDate amanha = LocalDate.now().plusDays(1);

        assertThrows(IllegalArgumentException.class,
                () -> ocorrencias.registrar(ana, "t1", TipoOcorrencia.FURTO, amanha, "teste"));
    }

    @Test
    @DisplayName("Registrar sem trecho e sem coordenada e recusado")
    void semTrechoESemCoordenadaFalha() {
        assertThrows(IllegalArgumentException.class,
                () -> ocorrencias.registrar(ana, "", TipoOcorrencia.FURTO, LocalDate.now(), "teste", 0, 0));
    }

    @Test
    @DisplayName("Registrar ocorrencia valida persiste e associa ao autor")
    void registrarOcorrenciaValida() {
        Ocorrencia o = ocorrencias.registrar(ana, "t1", TipoOcorrencia.ASSALTO, LocalDate.now(), "assalto");

        assertEquals(1, ocorrencias.listar().size());
        assertEquals("ana", o.getReportadoPor());
        assertEquals(TipoOcorrencia.ASSALTO, o.getTipo());
    }

    @Test
    @DisplayName("Filtro combina tipo e periodo")
    void filtroPorTipoEPeriodo() {
        ocorrencias.registrar(ana, "t1", TipoOcorrencia.ASSALTO, LocalDate.of(2026, 1, 10), "a");
        ocorrencias.registrar(ana, "t1", TipoOcorrencia.FURTO, LocalDate.of(2026, 1, 20), "b");
        ocorrencias.registrar(ana, "t1", TipoOcorrencia.ASSALTO, LocalDate.of(2026, 3, 1), "c");

        Periodo janeiro = new Periodo(LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 31));
        List<Ocorrencia> achadas = ocorrencias.filtrar(TipoOcorrencia.ASSALTO, janeiro);

        assertEquals(1, achadas.size());
        assertEquals("a", achadas.get(0).getDescricao());
    }

    @Test
    @DisplayName("Autor exclui a propria ocorrencia")
    void autorExcluiPropriaOcorrencia() {
        Ocorrencia o = ocorrencias.registrar(ana, "t1", TipoOcorrencia.FURTO, LocalDate.now(), "x");

        assertEquals(true, ocorrencias.excluir(o.getId(), ana));
        assertEquals(0, ocorrencias.listar().size());
    }
}
