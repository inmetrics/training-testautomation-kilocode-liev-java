# language: pt
# encoding: UTF-8

@cadastro_produto
Funcionalidade: Cadastro de Produto no Sistema
  Como um administrador do sistema
  Eu quero cadastrar novos produtos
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
    E devo ser redirecionado para a lista de produtos

  @regressao
  Cenário: Tentativa de cadastro de produto sem preencher campos obrigatórios
    Quando clico no botão de salvar
    Então devo permanecer na página de cadastro de produto
    E devo ver mensagens de erro para os campos obrigatórios

  @regressao
  Cenário: Tentativa de cadastro de produto com SKU duplicado
    Quando preencho o campo de nome do produto com "Smartphone Galaxy S22"
    E preencho o campo de SKU com "SAMS-S22-EXISTENTE"
    E preencho o campo de preço com "3999.99"
    E clico no botão de salvar
    Então devo permanecer na página de cadastro de produto
    E devo ver uma mensagem de erro informando que o SKU já existe

  @regressao
  Cenário: Tentativa de cadastro de produto com preço inválido
    Quando preencho o campo de nome do produto com "Smartphone Galaxy S22"
    E preencho o campo de SKU com "SAMS-S22-128GB"
    E preencho o campo de preço com "abc"
    E clico no botão de salvar
    Então devo permanecer na página de cadastro de produto
    E devo ver uma mensagem de erro no campo de preço

  @regressao
  Esquema do Cenário: Validação de campos obrigatórios no cadastro de produto
    Quando preencho o campo de nome do produto com "<nome>"
    E preencho o campo de SKU com "<sku>"
    E preencho o campo de preço com "<preco>"
    E clico no botão de salvar
    Então devo permanecer na página de cadastro de produto
    E devo ver mensagens de erro para os campos não preenchidos

    Exemplos:
      | nome                  | sku              | preco    |
      |                       | SAMS-S22-128GB   | 3999.99  |
      | Smartphone Galaxy S22 |                  | 3999.99  |
      | Smartphone Galaxy S22 | SAMS-S22-128GB   |          |

  @regressao
  Cenário: Cancelar cadastro de produto
    Quando preencho o campo de nome do produto com "Smartphone Galaxy S22"
    E preencho o campo de SKU com "SAMS-S22-128GB"
    E preencho o campo de preço com "3999.99"
    E clico no botão de cancelar
    Então devo ser redirecionado para a lista de produtos
    E o produto não deve ser cadastrado

  @regressao
  Cenário: Cadastro de produto com status inativo
    Quando preencho o campo de nome do produto com "Smartphone Galaxy S22"
    E preencho o campo de SKU com "SAMS-S22-128GB"
    E preencho o campo de preço com "3999.99"
    E seleciono a categoria "Eletrônicos"
    E preencho o campo de descrição com "Smartphone Samsung Galaxy S22 128GB"
    E preencho o campo de estoque com "50"
    E seleciono o status como "Inativo"
    E clico no botão de salvar
    Então o produto deve ser cadastrado com sucesso
    E devo ser redirecionado para a lista de produtos