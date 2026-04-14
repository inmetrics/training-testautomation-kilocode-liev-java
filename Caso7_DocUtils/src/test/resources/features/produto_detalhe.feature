# language: pt
# encoding: UTF-8

@produto
Funcionalidade: Visualização de detalhes do produto
  Como um usuário do sistema
  Eu quero visualizar os detalhes de um produto
  Para que eu possa obter mais informações antes de comprar

  Contexto:
    Dado que estou logado no sistema com usuário "standard_user" e senha "secret_sauce"
    E estou na página de produtos

  @CT001
  Cenário: Visualizar detalhes de um produto específico
    Quando clico no produto "Sauce Labs Backpack"
    Então devo ver a página de detalhes do produto
    E o nome do produto deve ser "Sauce Labs Backpack"
    E o preço do produto deve ser exibido
    E a descrição do produto deve ser exibida