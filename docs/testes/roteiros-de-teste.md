# Roteiros de teste manual

Execução realizada em **29/11/2026** sobre a aplicação web (`java -jar target/safewalk.jar`, `http://localhost:8080`), exercitando os endpoints REST reais (controller → service → persistência em CSV).

Cada roteiro segue o formato: **ID**, **objetivo**, **pré-condições**, **passos**, **resultado esperado**, **resultado obtido**, **status**, **evidência**.

Evidências (logs das requisições e respostas HTTP reais) ficam em [evidencias/](evidencias/).

## RT01 — Fluxo principal: cadastro + login

**Objetivo:** verificar que um visitante consegue criar conta e entrar.
**Pré-condições:** aplicação rodando, nenhum usuário com o login `teste01`.
**Passos:**
1. `POST /api/cadastro` com `{login: teste01, senha: 1234, nome: Teste}`.
2. `POST /api/login` com `{login: teste01, senha: 1234}`.

**Resultado esperado:** cadastro retorna HTTP 200 com o usuário; login retorna HTTP 200 e inicia a sessão (cookie).
**Resultado obtido:** cadastro HTTP 200 com `{"login":"teste01","nome":"Teste","perfil":"COMUM"}`; login HTTP 200 com `Set-Cookie: JSESSIONID=...`.
**Status:** ✅ Passou
**Evidência:** [evidencias/RT01-cadastro-login.txt](evidencias/RT01-cadastro-login.txt)

---

## RT02 — Fluxo principal: criar rota com trechos

**Objetivo:** validar que o usuário autenticado consegue registrar uma rota completa.
**Pré-condições:** usuário autenticado (sessão do RT01).
**Passos:**
1. `POST /api/rotas` com nome, horário e dois trechos (Rua A 0,8 km; Av B 1,2 km).

**Resultado esperado:** HTTP 200, rota criada com os dois trechos e distância total de 2,0 km.
**Resultado obtido:** HTTP 200 com a rota `Rota do Trabalho`, dono `teste01` e os dois trechos persistidos (0,8 + 1,2 = 2,0 km).
**Status:** ✅ Passou
**Evidência:** [evidencias/RT02-criar-rota.txt](evidencias/RT02-criar-rota.txt)

---

## RT03 — Validação de dados: senha curta

**Objetivo:** verificar o bloqueio no cadastro com senha inválida.
**Pré-condições:** aplicação rodando.
**Passos:**
1. `POST /api/cadastro` com senha de 2 caracteres.

**Resultado esperado:** HTTP 400 com mensagem `senha curta demais`; conta não é criada.
**Resultado obtido:** HTTP 400 com `{"mensagem":"senha curta demais"}`.
**Status:** ✅ Passou
**Evidência:** [evidencias/RT03-senha-curta.txt](evidencias/RT03-senha-curta.txt)

---

## RT04 — Validação de dados: login duplicado

**Objetivo:** impedir duas contas com o mesmo login.
**Pré-condições:** já existe o usuário `teste01` (criado no RT01).
**Passos:**
1. `POST /api/cadastro` reutilizando o login `teste01`.

**Resultado esperado:** HTTP 400 com mensagem `login ja existe`.
**Resultado obtido:** HTTP 400 com `{"mensagem":"login ja existe"}`.
**Status:** ✅ Passou
**Evidência:** [evidencias/RT04-login-duplicado.txt](evidencias/RT04-login-duplicado.txt)

---

## RT05 — Borda: data de ocorrência no futuro

**Objetivo:** impedir o registro de ocorrência com data posterior à atual.
**Pré-condições:** usuário autenticado.
**Passos:**
1. `POST /api/ocorrencias` com data de um ano no futuro.

**Resultado esperado:** HTTP 400 com mensagem `data no futuro`; ocorrência não é persistida.
**Resultado obtido:** HTTP 400 com `{"mensagem":"data no futuro"}`.
**Status:** ✅ Passou
**Evidência:** [evidencias/RT05-data-futura.txt](evidencias/RT05-data-futura.txt)

---

## Resumo

| ID | Fluxo | Status |
|----|-------|--------|
| RT01 | Cadastro + login (principal) | ✅ Passou |
| RT02 | Criar rota com trechos (principal) | ✅ Passou |
| RT03 | Senha curta (validação) | ✅ Passou |
| RT04 | Login duplicado (validação) | ✅ Passou |
| RT05 | Data futura (borda) | ✅ Passou |

**5 de 5 roteiros executados e aprovados**, com evidências registradas em [evidencias/](evidencias/).
