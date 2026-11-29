# language: pt
Funcionalidade: Indice de seguranca das rotas
  Para escolher caminhos mais seguros
  o pedestre precisa ver a classificacao de seguranca de cada rota

  Cenario: Rota sem ocorrencias e muito segura
    Dado uma rota diurna de 1 km sem ocorrencias
    Quando eu calculo o indice de seguranca
    Entao a classificacao e "A"

  Cenario: Assalto recente reduz a seguranca da rota
    Dado uma rota diurna de 1 km sem ocorrencias
    E um assalto registrado hoje no trecho
    Quando eu calculo o indice de seguranca
    Entao a classificacao e "C"
