package br.safewalk.bdd;

import br.safewalk.domain.IndiceSeguranca;
import br.safewalk.domain.Ocorrencia;
import br.safewalk.domain.PerfilUsuario;
import br.safewalk.domain.Rota;
import br.safewalk.domain.TipoOcorrencia;
import br.safewalk.domain.Trecho;
import br.safewalk.domain.Usuario;
import br.safewalk.service.AutenticacaoService;
import br.safewalk.service.CalculadoraIndice;
import br.safewalk.support.RepositorioUsuarioMemoria;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PassosSafeWalk {

    private final AutenticacaoService auth = new AutenticacaoService(new RepositorioUsuarioMemoria());
    private final CalculadoraIndice calculadora = new CalculadoraIndice();
    private final List<Ocorrencia> ocorrencias = new ArrayList<>();

    private Usuario cadastrado;
    private String senhaUsada;
    private boolean acessoConcedido;
    private Rota rota;
    private IndiceSeguranca indice;

    @Given("que nao existe usuario com login {string}")
    public void naoExisteUsuario(String login) {
        assertTrue(auth.buscarUsuario(login).isEmpty());
    }

    @When("eu cadastro o usuario {string} com senha {string} e nome {string}")
    public void cadastroUsuario(String login, String senha, String nome) {
        senhaUsada = senha;
        cadastrado = auth.cadastrar(login, senha, nome, PerfilUsuario.COMUM);
    }

    @Then("o cadastro e bem-sucedido")
    public void cadastroBemSucedido() {
        assertNotNull(cadastrado);
    }

    @Then("a senha nao fica armazenada em texto puro")
    public void senhaNaoFicaEmTextoPuro() {
        assertNotEquals(senhaUsada, cadastrado.getSenhaHash());
    }

    @Given("que existe o usuario {string} com senha {string}")
    public void existeUsuario(String login, String senha) {
        auth.cadastrar(login, senha, login, PerfilUsuario.COMUM);
    }

    @When("eu entro com login {string} e senha {string}")
    public void entro(String login, String senha) {
        acessoConcedido = auth.entrar(login, senha);
    }

    @Then("o acesso e concedido")
    public void acessoConcedido() {
        assertTrue(acessoConcedido);
    }

    @Then("o acesso e negado")
    public void acessoNegado() {
        assertFalse(acessoConcedido);
    }

    @Given("uma rota diurna de {int} km sem ocorrencias")
    public void rotaDiurna(int km) {
        rota = new Rota("r1", "ana", "Rota de teste", LocalTime.of(12, 0));
        rota.adicionarTrecho(new Trecho("t1", "Rua A", "Centro", km));
    }

    @Given("um assalto registrado hoje no trecho")
    public void assaltoHoje() {
        ocorrencias.add(new Ocorrencia("o1", "t1", TipoOcorrencia.ASSALTO, LocalDate.now(), "", "ana"));
    }

    @When("eu calculo o indice de seguranca")
    public void calculoIndice() {
        indice = calculadora.calcular(rota, ocorrencias);
    }

    @Then("a classificacao e {string}")
    public void classificacaoE(String esperada) {
        assertEquals(esperada, indice.getClassificacao());
    }
}
