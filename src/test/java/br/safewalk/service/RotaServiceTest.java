package br.safewalk.service;

import br.safewalk.domain.PerfilUsuario;
import br.safewalk.domain.Rota;
import br.safewalk.domain.Usuario;
import br.safewalk.support.RepositorioRotaMemoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RotaServiceTest {

    private RotaService rotas;
    private Usuario ana;
    private Usuario carlos;
    private Usuario moderador;

    @BeforeEach
    void setUp() {
        rotas = new RotaService(new RepositorioRotaMemoria());
        ana = new Usuario("ana", "h", "Ana", PerfilUsuario.COMUM);
        carlos = new Usuario("carlos", "h", "Carlos", PerfilUsuario.COMUM);
        moderador = new Usuario("mod", "h", "Moderador", PerfilUsuario.MODERADOR);
    }

    @Test
    @DisplayName("Nao cria rota com nome em branco")
    void naoCriaRotaSemNome() {
        assertThrows(IllegalArgumentException.class,
                () -> rotas.criar(ana, "  ", LocalTime.of(8, 0)));
    }

    @Test
    @DisplayName("Busca por nome e insensivel a maiusculas e por substring")
    void buscaPorNomeInsensivelAMaiusculas() {
        rotas.criar(ana, "Rota do Trabalho", LocalTime.of(8, 0));
        rotas.criar(ana, "Volta pra Casa", LocalTime.of(18, 0));

        List<Rota> achadas = rotas.buscarPorNome("TRABALHO");

        assertEquals(1, achadas.size());
        assertEquals("Rota do Trabalho", achadas.get(0).getNome());
    }

    @Test
    @DisplayName("Dono consegue excluir a propria rota")
    void donoExcluiPropriaRota() {
        Rota r = rotas.criar(ana, "Rota do Trabalho", LocalTime.of(8, 0));

        assertTrue(rotas.excluir(r.getId(), ana));
    }

    @Test
    @DisplayName("Usuario comum nao exclui rota de outro")
    void usuarioComumNaoExcluiRotaDeOutro() {
        Rota r = rotas.criar(ana, "Rota do Trabalho", LocalTime.of(8, 0));

        assertThrows(SecurityException.class, () -> rotas.excluir(r.getId(), carlos));
    }

    @Test
    @DisplayName("Moderador pode excluir rota de qualquer usuario")
    void moderadorExcluiRotaDeOutro() {
        Rota r = rotas.criar(ana, "Rota do Trabalho", LocalTime.of(8, 0));

        assertTrue(rotas.excluir(r.getId(), moderador));
    }

    @Test
    @DisplayName("Excluir rota inexistente retorna falso")
    void excluirRotaInexistenteRetornaFalso() {
        assertFalse(rotas.excluir("nao-existe", ana));
    }
}
