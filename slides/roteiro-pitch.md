# Roteiro de Pitch — SafeWalk

Duração alvo: **4 a 5 minutos**. Divisão sugerida para 4 integrantes indicada em cada bloco.

---

## 0. Antes de começar (checklist)

- [ ] Aplicação rodando (`java -jar target/safewalk.jar`) e navegador já aberto em `http://localhost:8080`
- [ ] Já logado, com localização ativada e 2 ou 3 ocorrências cadastradas perto de um trajeto conhecido
- [ ] Contato de emergência já preenchido (pra demo do SOS)
- [ ] Um destino em mente pra buscar ao vivo (ex: a faculdade)
- [ ] Segundo monitor ou aba com o GitHub (board + commits) pronta

---

## 1. Abertura e gancho — 30s *(Integrante 1)*

> "Quem aqui já precisou voltar pra casa a pé, à noite, e pensou: *será que esse caminho é seguro?*
> A gente abre o Google Maps e ele responde qual é o caminho **mais rápido**. Mas nenhum app responde qual é o **mais seguro**."

Pausa. Olhar pra plateia.

> "É esse problema que o **SafeWalk** resolve."

---

## 2. O problema — 40s *(Integrante 1)*

> "Pedestres não têm uma forma simples de comparar o risco entre dois caminhos.
> As informações sobre assalto, furto, iluminação ruim e acidente existem — mas estão espalhadas em grupos de bairro, redes sociais, boca a boca. Nada padronizado, nada no mapa.
> Quem anda a pé toma decisão no escuro, literalmente."

Público-alvo: estudantes, trabalhadores, entregadores, qualquer um que se desloca a pé em área urbana.

---

## 3. A solução — 40s *(Integrante 2)*

> "O SafeWalk é uma plataforma web que cruza **mapas interativos** com **ocorrências reportadas pela própria comunidade** e calcula um **índice de segurança** pra cada rota.
> Você digita pra onde quer ir, e o app não te mostra só o caminho mais curto — mostra as **alternativas ranqueadas por segurança**, e se precisar, **desvia automaticamente** das áreas de risco."

Transição para a demo:

> "Deixa eu mostrar na prática."

---

## 4. Demonstração ao vivo — 90s *(Integrante 2 narra, Integrante 3 opera)*

Roteiro da demo, na ordem:

1. **Tela inicial com o mapa** — "Essa é a tela principal. O ponto azul é a minha localização atual, pega por GPS."
2. **Buscar destino** — digita o endereço, mostra o autocomplete. "Busco meu destino aqui, com sugestões em tempo real."
3. **Rotas aparecem** — "Pronto. O app traçou as rotas possíveis e avaliou cada uma. Olha aqui embaixo: cada rota tem distância, tempo e uma nota de segurança de A a E."
4. **Mostrar os círculos vermelhos** — "Esses círculos são as ocorrências reportadas e a área de influência delas. A rota recomendada é a que passa longe delas."
5. **Reportar uma ocorrência** — clica no botão de alerta, marca um ponto no caminho da melhor rota, registra. "Vou simular que acabei de ver algo suspeito aqui."
6. **Re-avaliação automática** — "Olha o que acontece: o app recalcula na hora e agora oferece uma **rota de desvio** que evita o ponto que acabei de marcar."
7. **Botão SOS** *(Integrante 3)* — "E se a pior situação acontecer: o botão de emergência. Ele pega minha localização, dispara uma mensagem pro meu contato de confiança e aciona a polícia." (mostrar a simulação animada) "Aqui é uma simulação pra apresentação, mas a estrutura pra plugar SMS real já está pronta."

---

## 5. Diferenciais — 30s *(Integrante 3)*

- **Dado da comunidade**, não da mídia — atualizado por quem vive o bairro.
- O índice considera **recência** (ocorrência antiga pesa menos) e **horário** (a mesma rua é mais perigosa à noite).
- **Desvio automático** validado — só sugere o desvio se ele realmente evita o risco.
- **Zero custo**: roda sobre OpenStreetMap, sem nenhuma API paga.

---

## 6. Tecnologia e arquitetura — 30s *(Integrante 4)*

> "Por trás disso, o projeto é feito em **Java com Spring Boot**, organizado em **camadas**: domínio, serviço, infraestrutura e interface. São mais de 30 classes autorais.
> O coração é a **calculadora de índice de segurança**, nossa regra de negócio: ela combina peso por tipo de ocorrência, decaimento no tempo, densidade por quilômetro e fator noturno.
> No front, mapa com Leaflet, rotas com OSRM e geocodificação com Nominatim — tudo aberto."

---

## 7. Estado atual e próximos passos — 20s *(Integrante 4)*

> "Hoje o SafeWalk já faz tudo que mostramos: cadastro, mapa, rotas avaliadas, desvio e emergência.
> Os próximos passos são a bateria de testes automatizados, o teste de usabilidade com usuários reais e, no futuro, alertas em tempo real."

---

## 8. Fechamento — 20s *(Integrante 1)*

> "O Google Maps te leva mais rápido. O SafeWalk te leva mais seguro.
> Porque chegar em casa bem não devia depender da sorte."

Pausa. Agradecer.

> "Obrigado — ficamos à disposição pras perguntas."

---

## Dicas de execução

- **Ensaie a demo pelo menos 3 vezes.** O maior risco de um pitch é a demo travar. Tenha um plano B: prints ou um vídeo curto gravado.
- **Fale com a plateia, não com a tela.** Quem opera o computador não é quem narra.
- **Tempo é rei.** Se passar de 5 min, corte o bloco 6 (arquitetura) — é o mais sacrificável num pitch.
- **Abra e feche com a mesma ideia** ("mais rápido" vs "mais seguro") — dá sensação de fechamento.
- Se perguntarem "e se não tiver internet / GPS?": responda que há entrada manual de endereço como fallback e que dados já carregados ficam no mapa.
- Se perguntarem sobre privacidade: a localização só é usada no momento do cálculo e não é compartilhada com terceiros.

## Perguntas prováveis da banca

| Pergunta | Resposta curta |
|----------|----------------|
| Como vocês evitam ocorrência falsa / spam? | Hoje toda ocorrência fica ligada a um usuário autenticado; o próximo passo é moderação por perfil (já temos o papel MODERADOR no modelo). |
| O desvio sempre funciona? | Não — se só existe um caminho físico, não há como desviar. O app é honesto e mostra isso nos rótulos das rotas. |
| Por que não usaram Google Maps? | A API do Google exige cobrança. Optamos por OpenStreetMap pra manter o custo zero e o código aberto. |
| O SOS liga de verdade? | Na apresentação é simulado. A arquitetura permite integrar SMS (ex.: Twilio) e o link `tel:` pra ligação real. |
