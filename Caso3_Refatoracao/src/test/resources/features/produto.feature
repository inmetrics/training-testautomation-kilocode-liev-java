# language: pt
# encoding: UTF-8

@produto
Funcionalidade: Cadastro e Visualização de Produtos
  Como um administrador do sistema
  Eu quero cadastrar e visualizar produtos
  Para que eles possam ser disponibilizados para venda

  Contexto:
    Dado que estou na página de cadastro de produto

  @smoke @regressao
  Cenário: Cadastro de produto com sucesso usando dados válidos
    Quando preencho o campo de nome do produto com "Smartphone Galaxy S22"
    E preencho o campo de SKU com "SAMS-S22-128GB"
    E preencho o campo de preço com "3999.99"
    E seleciono a categoria "Eletrônicos"
    E preencho o campo de descrição com "Smartphone Samsung Galaxy S22 128GB"
    E preencho o campo de estoque com "50"
    E seleciono o status como "Ativo"
    E clico no botão de salvar
    Então o produto deve ser cadastrado com sucesso

  @regressao
  Cenário: Visualização de preço promocional
    Quando preencho o campo de preço com "1000.00"
    E preencho o campo de preço promocional com "800.00"
    Então o preço final deve ser exibido como "R$ 800,00"
    E o percentual de desconto deve ser calculado corretamente

  @regressao
  Cenário: Visualização de preço parcelado
    Quando preencho o campo de preço com "1200.00"
    Então o preço parcelado em 12 vezes deve ser exibido corretamente