# Demonstração KiloCode - Refatoração de Identificador

Este projeto demonstra como o KiloCode pode ser utilizado para identificar e corrigir automaticamente um identificador incorreto em um Page Object, economizando tempo e reduzindo a complexidade do processo de depuração.

## Estrutura do Projeto

O projeto é uma automação de testes para o site [SauceDemo](https://www.saucedemo.com/) utilizando Selenium, Serenity BDD e Cucumber.

```
Caso5_refatoracao_tela/
├── src/
│   └── test/
│       ├── java/
│       │   └── br/
│       │       └── com/
│       │           └── saucedemo/
│       │               ├── pageobjects/
│       │               │   ├── BasePage.java
│       │               │   ├── LoginPage.java
│       │               │   ├── ProductDetailPage.java
│       │               │   └── ProductsPage.java
│       │               ├── runners/
│       │               │   └── ProdutoRunner.java
│       │               └── steps/
│       │                   └── ProdutoSteps.java
│       └── resources/
│           ├── features/
│           │   └── produto_detalhe.feature
│           └── serenity.conf
├── pom.xml
├── guia_apresentacao.md
├── relatorio_correcao.txt
└── README.md
```

## Caso de Uso

O caso de uso demonstra como o KiloCode pode ser utilizado para identificar e corrigir um identificador incorreto em um Page Object. O cenário é o seguinte:

1. Existe uma classe Page Object (`ProductDetailPage.java`) que representa a página de detalhes de um produto
2. Um dos identificadores (`inventory_details_name_incorrect`) está incorreto
3. O teste falha ao tentar localizar o elemento na página
4. O KiloCode é utilizado para identificar e corrigir o problema

## Fluxo Tradicional vs. Fluxo com KiloCode

### Fluxo Tradicional (Ineficiente)
1. Rodar o teste automático e verificar que o identificador está dando erro na automação
2. Entrar no site e navegar até a página com o problema
3. Encontrar o elemento e obter o identificador correto
4. Corrigir o identificador na classe Page Object
5. Rodar o teste novamente e verificar se funcionou

### Fluxo com KiloCode (Eficiente)
1. Escrever um prompt direto no agente: "O teste da tag CT001 está quebrando, analise qual/quais elementos estão quebrando, corrija e reteste. Gere um relatório em txt com a análise e alterações realizadas"
2. O KiloCode executa o teste, identifica o erro, corrige o identificador, retesta e gera um relatório detalhado

## Como Executar o Projeto

### Pré-requisitos
- Java 11 ou superior
- Maven
- Chrome ou Firefox

### Executando os Testes
```bash
cd Caso5_refatoracao_tela
mvn clean verify -Dtest=ProdutoRunner
```

## Arquivos de Demonstração

- **guia_apresentacao.md**: Roteiro detalhado para apresentação do caso de uso
- **relatorio_correcao.txt**: Exemplo de relatório gerado pelo KiloCode após a correção do identificador

## Credenciais para Acesso ao SauceDemo

- **Usuário**: standard_user
- **Senha**: secret_sauce