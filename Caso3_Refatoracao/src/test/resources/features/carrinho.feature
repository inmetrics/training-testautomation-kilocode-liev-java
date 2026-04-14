# language: pt
# encoding: UTF-8

@carrinho
Funcionalidade: Gerenciamento do Carrinho de Compras
  Como um cliente do sistema
  Eu quero gerenciar meu carrinho de compras
  Para que eu possa finalizar minhas compras

  Contexto:
    Dado que estou na página do carrinho

  @smoke @regressao
  Cenário: Visualização de carrinho com produtos
    Então o carrinho deve conter 3 produtos
    E o valor total do carrinho deve ser "R$ 5.999,97"

  @regressao
  Cenário: Remoção de produto do carrinho
    Quando removo o produto na posição 1
    Então o carrinho deve conter 2 produtos
    E o valor total do carrinho deve ser atualizado

  @regressao
  Cenário: Alteração de quantidade de produto no carrinho
    Quando altero a quantidade do produto na posição 1 para 2
    Então o valor total do carrinho deve ser atualizado

  @regressao
  Cenário: Cálculo de frete para compras abaixo de R$ 100,00
    Quando o valor total do carrinho é menor que R$ 100,00
    Então o valor do frete deve ser calculado corretamente
    E o valor total com frete deve ser calculado corretamente

  @regressao
  Cenário: Cálculo de frete para compras entre R$ 100,00 e R$ 200,00
    Quando o valor total do carrinho está entre R$ 100,00 e R$ 200,00
    Então o valor do frete deve ser calculado corretamente
    E o valor total com frete deve ser calculado corretamente

  @regressao
  Cenário: Frete grátis para compras acima de R$ 200,00
    Quando o valor total do carrinho é maior que R$ 200,00
    Então o valor do frete deve ser calculado corretamente
    E o valor total com frete deve ser calculado corretamente