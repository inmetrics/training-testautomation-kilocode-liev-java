# language: pt
# encoding: UTF-8

@api_example @usuario_example
Funcionalidade: Gerenciamento de Usuários via API
  Como um administrador do sistema
  Eu quero gerenciar usuários através da API
  Para que eu possa manter o cadastro de usuários atualizado

  Contexto:
    Dado que possuo um token de autenticação válido

  @smoke_example @regressao_example
  Cenário: Buscar todos os usuários com sucesso
    Quando busco todos os usuários
    Então o código de status da resposta deve ser 200
    E a resposta deve conter 5 usuários

  @regressao_example
  Cenário: Buscar usuário por ID com sucesso
    Quando busco o usuário com ID 1
    Então o código de status da resposta deve ser 200
    E a resposta deve conter um usuário com nome "Administrador"

  @regressao_example
  Cenário: Buscar usuário por ID inexistente
    Quando busco o usuário com ID 9999
    Então o código de status da resposta deve ser 404

  @regressao_example
  Cenário: Buscar usuários por nome
    Quando busco usuários com nome "João"
    Então o código de status da resposta deve ser 200
    E a resposta deve conter 2 usuários

  @smoke @regressao_example
  Cenário: Cadastrar novo usuário com sucesso
    Dado que possuo um usuário para cadastro com nome "Novo Usuário", email "novo@exemplo.com" e senha "senha123"
    Quando cadastro o usuário
    Então o código de status da resposta deve ser 201
    E o usuário deve ter sido criado com sucesso

  @regressao_example
  Cenário: Tentar cadastrar usuário com email já existente
    Dado que possuo um usuário para cadastro com nome "Usuário Duplicado", email "admin@exemplo.com" e senha "senha123"
    Quando cadastro o usuário
    Então o código de status da resposta deve ser 400

  @regressao_example
  Cenário: Atualizar usuário com sucesso
    Dado que possuo um usuário para cadastro com nome "Usuário Atualizado", email "atualizado@exemplo.com" e senha "senha123"
    Quando atualizo o usuário com ID 2
    Então o código de status da resposta deve ser 200
    E o usuário deve ter sido atualizado com sucesso

  @regressao_example
  Cenário: Atualizar parcialmente um usuário
    Quando atualizo parcialmente o usuário com ID 3 alterando o campo "nome" para "Nome Parcialmente Atualizado"
    Então o código de status da resposta deve ser 200
    E a resposta deve conter um usuário com nome "Nome Parcialmente Atualizado"

  @regressao_example
  Cenário: Excluir usuário com sucesso
    Quando excluo o usuário com ID 4
    Então o código de status da resposta deve ser 204
    E o usuário deve ter sido excluído com sucesso

  @regressao_example
  Cenário: Tentar excluir usuário inexistente
    Quando excluo o usuário com ID 9999
    Então o código de status da resposta deve ser 404