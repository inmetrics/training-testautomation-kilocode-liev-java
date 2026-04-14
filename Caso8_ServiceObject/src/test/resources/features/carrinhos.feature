# language: pt
# encoding: UTF-8

@api @carrinhos
Funcionalidade: Gerenciamento de carrinhos via API
  Como um usuário do sistema
  Eu quero gerenciar meu carrinho de compras através da API
  Para que eu possa realizar compras no e-commerce

  Contexto:
    Dado que possuo um token de autenticação válido

  @smoke @regressao
  Cenário: Listar todos os carrinhos com sucesso
    Quando busco todos os carrinhos
    Então o código de status da resposta de carrinho deve ser 200
    E a resposta de carrinho deve conter uma lista de carrinhos

  @regressao
  Cenário: Buscar carrinho por ID com sucesso
    Dado que existe um carrinho cadastrado
    Quando busco o carrinho pelo ID
    Então o código de status da resposta de carrinho deve ser 200
    E a resposta de carrinho deve conter os dados do carrinho

  @regressao
  Cenário: Buscar carrinho por ID inexistente
    Quando busco o carrinho com ID "ID_INEXISTENTE"
    Então o código de status da resposta de carrinho deve ser 400
    E a resposta de carrinho deve conter a mensagem "Carrinho não encontrado"

  @smoke @regressao
  Cenário: Cadastrar novo carrinho com sucesso
    Dado que estou autenticado como usuário
    E que não possuo nenhum carrinho cadastrado
    E que existem produtos disponíveis em estoque
    E que possuo dados para cadastro de um novo carrinho com os seguintes produtos:
      | idProduto | quantidade |
      | ID_PROD_1 | 1          |
    Quando cadastro o carrinho
    Então o código de status da resposta de carrinho deve ser 201
    E a resposta de carrinho deve conter a mensagem "Cadastro realizado com sucesso"
    
  @regressao
  Cenário: Tentar cadastrar novo carrinho quando já existe um
    Dado que estou autenticado como usuário
    E que existem produtos disponíveis em estoque
    E que possuo dados para cadastro de um novo carrinho com os seguintes produtos:
      | idProduto | quantidade |
      | ID_PROD_1 | 2          |
      | ID_PROD_2 | 1          |
    Quando cadastro o carrinho
    Então o código de status da resposta de carrinho deve ser 400
    E a resposta de carrinho deve conter a mensagem "Não é permitido ter mais de 1 carrinho"

  @regressao
  Cenário: Tentar cadastrar carrinho com produto inexistente
    Dado que estou autenticado como usuário
    E que possuo dados para cadastro de um novo carrinho com os seguintes produtos:
      | idProduto       | quantidade |
      | ID_INEXISTENTE  | 1          |
    Quando cadastro o carrinho
    Então o código de status da resposta de carrinho deve ser 400
    E a resposta de carrinho deve conter a mensagem "Não é permitido ter mais de 1 carrinho"

  @regressao
  Cenário: Tentar cadastrar carrinho com produto sem estoque suficiente
    Dado que estou autenticado como usuário
    E que existe um produto com quantidade insuficiente em estoque para carrinho
    E que possuo dados para cadastro de um novo carrinho com os seguintes produtos:
      | idProduto | quantidade |
      | ID_PROD_3 | 100        |
    Quando cadastro o carrinho
    Então o código de status da resposta de carrinho deve ser 400
    E a resposta de carrinho deve conter a mensagem "Não é permitido ter mais de 1 carrinho"

  @regressao
  Cenário: Tentar cadastrar carrinho com produto duplicado
    Dado que estou autenticado como usuário
    E que existem produtos disponíveis em estoque
    E que possuo dados para cadastro de um novo carrinho com os seguintes produtos:
      | idProduto | quantidade |
      | ID_PROD_1 | 1          |
      | ID_PROD_1 | 2          |
    Quando cadastro o carrinho
    Então o código de status da resposta de carrinho deve ser 400
    E a resposta de carrinho deve conter a mensagem "Não é permitido ter mais de 1 carrinho"

  @regressao
  Cenário: Tentar cadastrar mais de um carrinho para o mesmo usuário
    Dado que estou autenticado como usuário
    E que já possuo um carrinho cadastrado
    E que possuo dados para cadastro de um novo carrinho com os seguintes produtos:
      | idProduto | quantidade |
      | ID_PROD_1 | 1          |
    Quando cadastro o carrinho
    Então o código de status da resposta de carrinho deve ser 400
    E a resposta de carrinho deve conter a mensagem "Não é permitido ter mais de 1 carrinho"

  @regressao
  Cenário: Concluir compra com sucesso
    Dado que estou autenticado como usuário
    E que possuo um carrinho cadastrado
    Quando concluo a compra
    Então o código de status da resposta de carrinho deve ser 200
    E a resposta de carrinho deve conter a mensagem "Registro excluído com sucesso"

  @regressao
  Cenário: Cancelar compra com sucesso
    Dado que estou autenticado como usuário
    E que possuo um carrinho cadastrado
    Quando cancelo a compra
    Então o código de status da resposta de carrinho deve ser 200
    E a resposta de carrinho deve conter a mensagem "Registro excluído com sucesso" ou "Não foi encontrado carrinho para esse usuário"