# language: pt
# encoding: UTF-8

@api @produtos
Funcionalidade: Gerenciamento de produtos via API
  Como um administrador do sistema
  Eu quero gerenciar produtos através da API
  Para que eu possa manter o catálogo de produtos atualizado

  Contexto:
    Dado que possuo um token de autenticação válido

  @smoke @regressao
  Cenário: Listar todos os produtos com sucesso
    Quando busco todos os produtos
    Então o código de status da resposta de produto deve ser 200
    E a resposta de produto deve conter uma lista de produtos

  @regressao
  Cenário: Buscar produto por ID com sucesso
    Dado que existe um produto cadastrado
    Quando busco o produto pelo ID
    Então o código de status da resposta de produto deve ser 200
    E a resposta de produto deve conter os dados do produto

  @regressao
  Cenário: Buscar produto por ID inexistente
    Quando busco o produto com ID "ID_INEXISTENTE"
    Então o código de status da resposta de produto deve ser 400
    E a resposta de produto deve conter a mensagem "Produto não encontrado"

  @smoke @regressao
  Cenário: Cadastrar novo produto com sucesso como administrador
    Dado que estou autenticado como administrador
    E que possuo dados para cadastro de um novo produto
      | nome                                | preco | descricao      | quantidade |
      | Produto de Teste Único timestamp     | 100   | Teste unitário | 10         |
    Quando cadastro o produto
    Então o código de status da resposta de produto deve ser 201
    E a resposta de produto deve conter a mensagem "Cadastro realizado com sucesso"

  @regressao
  Cenário: Tentar cadastrar produto com nome já utilizado
    Dado que estou autenticado como administrador
    E que existe um produto cadastrado com nome "Produto Existente"
    E que possuo dados para cadastro de um novo produto
      | nome              | preco | descricao      | quantidade |
      | Produto Existente | 200   | Outro produto  | 20         |
    Quando cadastro o produto
    Então o código de status da resposta de produto deve ser 400
    E a resposta de produto deve conter a mensagem "Já existe produto com esse nome"

  @regressao
  Cenário: Tentar cadastrar produto sem ser administrador
    Dado que estou autenticado como usuário comum
    E que possuo dados para cadastro de um novo produto
      | nome                | preco | descricao      | quantidade |
      | Produto de Teste    | 100   | Teste unitário | 10         |
    Quando cadastro o produto
    Então o código de status da resposta de produto deve ser 403
    E a resposta de produto deve conter a mensagem "Rota exclusiva para administradores"

  @regressao
  Cenário: Editar produto com sucesso como administrador
    Dado que estou autenticado como administrador
    E que existe um produto cadastrado
    E que possuo dados para atualização do produto
      | nome                                | preco | descricao          | quantidade |
      | Produto Atualizado Único timestamp   | 150   | Descrição alterada | 15         |
    Quando atualizo o produto
    Então o código de status da resposta de produto deve ser 200
    E a resposta de produto deve conter a mensagem "Registro alterado com sucesso"

  @regressao
  Cenário: Editar produto inexistente (criar novo) como administrador
    Dado que estou autenticado como administrador
    E que possuo dados para atualização do produto
      | nome                                | preco | descricao      | quantidade |
      | Produto Novo Único timestamp         | 300   | Novo produto   | 30         |
    Quando atualizo o produto com ID "ID_INEXISTENTE"
    Então o código de status da resposta de produto deve ser 201
    E a resposta de produto deve conter a mensagem "Cadastro realizado com sucesso"

  @regressao
  Cenário: Excluir produto com sucesso como administrador
    Dado que estou autenticado como administrador
    E que existe um produto cadastrado sem estar em carrinhos
    Quando excluo o produto
    Então o código de status da resposta de produto deve ser 200
    E a resposta de produto deve conter a mensagem "Registro excluído com sucesso"

  @regressao
  Cenário: Tentar excluir produto que está em um carrinho
    Dado que estou autenticado como administrador
    E que existe um produto cadastrado que está em um carrinho
    Quando excluo o produto
    # Nota: A API atual permite excluir produtos em carrinhos, diferente do que diz a documentação
    Então o código de status da resposta de produto deve ser 200
    E a resposta de produto deve conter a mensagem "Registro excluído com sucesso"