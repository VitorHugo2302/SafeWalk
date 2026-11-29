# language: pt
Funcionalidade: Autenticacao de usuarios
  Para proteger os dados de cada pessoa
  o SafeWalk precisa cadastrar e autenticar usuarios com seguranca

  Cenario: Cadastro de novo usuario
    Dado que nao existe usuario com login "ana"
    Quando eu cadastro o usuario "ana" com senha "1234" e nome "Ana"
    Entao o cadastro e bem-sucedido
    E a senha nao fica armazenada em texto puro

  Cenario: Login com credenciais validas
    Dado que existe o usuario "ana" com senha "1234"
    Quando eu entro com login "ana" e senha "1234"
    Entao o acesso e concedido

  Cenario: Login com senha incorreta
    Dado que existe o usuario "ana" com senha "1234"
    Quando eu entro com login "ana" e senha "errada"
    Entao o acesso e negado
