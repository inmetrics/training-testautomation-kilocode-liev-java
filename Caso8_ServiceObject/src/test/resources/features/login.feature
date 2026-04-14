# language: pt
# encoding: UTF-8

@api @login
Funcionalidade: Autenticação de usuários via API
  Como um usuário do sistema
  Eu quero me autenticar através da API
  Para que eu possa acessar funcionalidades restritas

  @smoke @regressao
  Cenário: Realizar login com sucesso
    # Vamos criar um novo usuário e usar suas credenciais para garantir o login bem-sucedido
    Dado que possuo dados para cadastro de um novo usuário para login
    E cadastro esse usuário com sucesso
    E que possuo um usuário cadastrado com email do usuário criado
    Quando realizo login com essas credenciais
    Então o código de status da resposta de login deve ser 200
    E a resposta de login deve conter a mensagem "Login realizado com sucesso"
    E a resposta de login deve conter um token de autorização

  @regressao
  Cenário: Tentar login com email inválido
    Dado que possuo credenciais com email "email_invalido@qa.com" e senha "teste"
    Quando realizo login com essas credenciais
    Então o código de status da resposta de login deve ser 401
    E a resposta de login deve conter a mensagem "Email e/ou senha inválidos"

  @regressao
  Cenário: Tentar login com senha inválida
    Dado que possuo credenciais com email "fulano@qa.com" e senha "senha_invalida"
    Quando realizo login com essas credenciais
    Então o código de status da resposta de login deve ser 401
    E a resposta de login deve conter a mensagem "Email e/ou senha inválidos"

  @regressao
  Cenário: Tentar login com campos vazios
    Dado que possuo credenciais com email "" e senha ""
    Quando realizo login com essas credenciais
    Então o código de status da resposta de login deve ser 400
    E a resposta de login deve conter mensagens de validação