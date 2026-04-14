# language: pt
# encoding: UTF-8

@login
Funcionalidade: Login no Sistema
  Como um usuário do sistema
  Eu quero fazer login na aplicação
  Para que eu possa acessar as funcionalidades restritas

  Contexto:
    Dado que estou na página de login

  @smoke @regressao
  Cenário: Login com sucesso usando credenciais válidas
    Quando preencho o campo de usuário com "admin"
    E preencho o campo de senha com "admin123"
    E clico no botão de login
    Então devo ser redirecionado para a página inicial logada
    E devo ver o nome do usuário "Administrador" no cabeçalho

  @regressao
  Cenário: Tentativa de login com senha incorreta
    Quando preencho o campo de usuário com "admin"
    E preencho o campo de senha com "senhaerrada"
    E clico no botão de login
    Então devo permanecer na página de login
    E devo ver uma mensagem de erro informando que as credenciais são inválidas

  @regressao
  Cenário: Tentativa de login com usuário inexistente
    Quando preencho o campo de usuário com "usuarioinexistente"
    E preencho o campo de senha com "qualquersenha"
    E clico no botão de login
    Então devo permanecer na página de login
    E devo ver uma mensagem de erro informando que as credenciais são inválidas

  @regressao
  Esquema do Cenário: Tentativa de login com campos em branco
    Quando preencho o campo de usuário com "<usuario>"
    E preencho o campo de senha com "<senha>"
    E clico no botão de login
    Então devo permanecer na página de login
    E devo ver uma mensagem de erro

    Exemplos:
      | usuario | senha     |
      |         | admin123  |
      | admin   |           |
      |         |           |

  @regressao
  Cenário: Logout após login bem-sucedido
    Quando faço login com usuário "admin" e senha "admin123"
    E clico no botão de logout
    Então devo ser redirecionado para a página inicial não logada