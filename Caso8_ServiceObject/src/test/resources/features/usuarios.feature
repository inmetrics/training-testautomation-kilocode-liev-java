# language: pt
# encoding: UTF-8

@api @usuarios
Funcionalidade: Gerenciamento de usuários via API
  Como um administrador do sistema
  Eu quero gerenciar usuários através da API
  Para que eu possa manter o cadastro de usuários atualizado

  Contexto:
    Dado que possuo um token de autenticação válido

  @smoke @regressao
  Cenário: Listar todos os usuários com sucesso
    Quando busco todos os usuários
    Então o código de status da resposta de usuário deve ser 200
    E a resposta de usuário deve conter uma lista de usuários

  @regressao
  Cenário: Buscar usuário por ID com sucesso
    Dado que existe um usuário cadastrado
    Quando busco o usuário pelo ID
    Então o código de status da resposta de usuário deve ser 200
    E a resposta de usuário deve conter os dados do usuário

  @regressao
  Cenário: Buscar usuário por ID inexistente
    Quando busco o usuário com ID "ID_INEXISTENTE"
    Então o código de status da resposta de usuário deve ser 400
    E a resposta de usuário deve conter a mensagem "Usuário não encontrado"

  @smoke @regressao
  Cenário: Cadastrar novo usuário com sucesso
    Dado que possuo dados para cadastro de um novo usuário
      | nome          | email                | password | administrador |
      | Novo Usuário  | novo.usuario@qa.com  | teste123 | false         |
    Quando cadastro o usuário
    Então o código de status da resposta de usuário deve ser 201
    E a resposta de usuário deve conter a mensagem "Cadastro realizado com sucesso"
    E a resposta de usuário deve conter o ID do usuário criado

  @regressao
  Cenário: Cadastrar usuário administrador com sucesso
    Dado que possuo dados para cadastro de um novo usuário
      | nome          | email                | password | administrador |
      | Novo Admin    | novo.admin@qa.com    | teste123 | true          |
    Quando cadastro o usuário
    Então o código de status da resposta de usuário deve ser 201
    E a resposta de usuário deve conter a mensagem "Cadastro realizado com sucesso"
    E a resposta de usuário deve conter o ID do usuário criado

  @regressao
  Cenário: Tentar cadastrar usuário com email já utilizado
    Dado que existe um usuário cadastrado com email "usuario.existente@qa.com"
    E que possuo dados para cadastro de um novo usuário
      | nome          | email                    | password | administrador |
      | Outro Usuário | usuario.existente@qa.com | teste123 | false         |
    Quando cadastro o usuário
    Então o código de status da resposta de usuário deve ser 400
    E a resposta de usuário deve conter a mensagem "Este email já está sendo usado"

  @regressao
  Cenário: Editar usuário com sucesso
    Dado que existe um usuário cadastrado
    E que possuo dados para atualização do usuário
      | nome              | email                                | password | administrador |
      | Usuário Atualizado| usuario.atualizado.timestamp@qa.com  | teste123 | false         |
    Quando atualizo o usuário
    Então o código de status da resposta de usuário deve ser 200
    E a resposta de usuário deve conter a mensagem "Registro alterado com sucesso"

  @regressao
  Cenário: Editar usuário inexistente (criar novo)
    Dado que possuo dados para atualização do usuário
      | nome              | email                | password | administrador |
      | Usuário Novo      | usuario.novo@qa.com  | teste123 | false         |
    Quando atualizo o usuário com ID "ID_INEXISTENTE"
    Então o código de status da resposta de usuário deve ser 201
    E a resposta de usuário deve conter a mensagem "Cadastro realizado com sucesso"

  @regressao
  Cenário: Excluir usuário com sucesso
    Dado que existe um usuário cadastrado sem carrinho
    Quando excluo o usuário
    Então o código de status da resposta de usuário deve ser 200
    E a resposta de usuário deve conter a mensagem "Registro excluído com sucesso"

  @regressao
  Cenário: Tentar excluir usuário com carrinho
    Dado que existe um usuário cadastrado com carrinho
    Quando excluo o usuário
    Então o código de status da resposta de usuário deve ser 400
    E a resposta de usuário deve conter a mensagem "Não é permitido excluir usuário com carrinho cadastrado"