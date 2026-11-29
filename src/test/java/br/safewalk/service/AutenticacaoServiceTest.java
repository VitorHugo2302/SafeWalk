package br.safewalk.service;

import br.safewalk.domain.PerfilUsuario;
import br.safewalk.domain.Usuario;
import br.safewalk.support.RepositorioUsuarioMemoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AutenticacaoServiceTest {

    private AutenticacaoService auth;

    @BeforeEach
    void setUp() {
        auth = new AutenticacaoService(new RepositorioUsuarioMemoria());
    }

    @Test
    @DisplayName("Cadastro guarda a senha apenas como hash, nunca em texto puro")
    void cadastroArmazenaSenhaComoHash() {
        Usuario u = auth.cadastrar("ana", "1234", "Ana", PerfilUsuario.COMUM);

        assertNotEquals("1234", u.getSenhaHash());
        assertTrue(u.getSenhaHash().length() >= 64);
    }

    @Test
    @DisplayName("Cadastro com senha curta e recusado")
    void cadastroComSenhaCurtaFalha() {
        assertThrows(IllegalArgumentException.class,
                () -> auth.cadastrar("ana", "12", "Ana", PerfilUsuario.COMUM));
    }

    @Test
    @DisplayName("Nao permite dois usuarios com o mesmo login")
    void loginDuplicadoFalha() {
        auth.cadastrar("ana", "1234", "Ana", PerfilUsuario.COMUM);

        assertThrows(IllegalArgumentException.class,
                () -> auth.cadastrar("ana", "9999", "Outra Ana", PerfilUsuario.COMUM));
    }

    @Test
    @DisplayName("Entrar com credenciais corretas inicia a sessao")
    void entrarComCredenciaisValidas() {
        auth.cadastrar("ana", "1234", "Ana", PerfilUsuario.COMUM);

        assertTrue(auth.entrar("ana", "1234"));
        assertTrue(auth.autenticado());
        assertTrue(auth.atual().getLogin().equals("ana"));
    }

    @Test
    @DisplayName("Entrar com senha errada nao autentica")
    void entrarComSenhaErradaFalha() {
        auth.cadastrar("ana", "1234", "Ana", PerfilUsuario.COMUM);

        assertFalse(auth.entrar("ana", "errada"));
        assertFalse(auth.autenticado());
    }

    @Test
    @DisplayName("Sair encerra a sessao")
    void sairEncerraSessao() {
        auth.cadastrar("ana", "1234", "Ana", PerfilUsuario.COMUM);
        auth.entrar("ana", "1234");

        auth.sair();

        assertFalse(auth.autenticado());
        assertNull(auth.atual());
    }
}
