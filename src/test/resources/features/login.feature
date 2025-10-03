# language: pt

Funcionalidade: Login na plataforma Sauce Demo

  @teste
  Cenário: Login com credenciais válidas
    Dado o usuário está na página de login
    Quando ele insere o usuário "standard_user" e a senha "secret_sauce"
    E clica no botão de login
    Então o sistema exibe a página de inventário