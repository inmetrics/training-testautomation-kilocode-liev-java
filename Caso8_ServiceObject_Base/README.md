# Automação de Testes de API com Service Object Pattern

Este projeto demonstra a implementação do padrão Service Object para automação de testes de API utilizando Java, Cucumber, Serenity BDD e Rest-Assured.

## Estrutura do Projeto

```
Caso8_ServiceObject/
├── src/
│   └── test/
│       ├── java/
│       │   └── br/
│       │       └── com/
│       │           └── tim/
│       │               └── api/
│       │                   ├── config/           # Configurações do projeto
│       │                   │   └── RestAssuredConfig.java
│       │                   ├── models/           # Modelos de dados (POJOs)
│       │                   │   └── Usuario.java
│       │                   ├── runners/          # Classes para execução dos testes
│       │                   │   └── UsuarioRunner.java
│       │                   ├── services/         # Service Objects
│       │                   │   ├── BaseService.java
│       │                   │   └── UsuarioService.java
│       │                   └── steps/            # Steps do Cucumber
│       │                       └── UsuarioSteps.java
│       └── resources/
│           ├── features/        # Arquivos .feature do Cucumber
│           │   └── usuario.feature
│           └── serenity.conf    # Configuração do Serenity
└── pom.xml                      # Configuração do Maven
```

## Stack Tecnológica

- **Java 17**: Linguagem de programação
- **Maven**: Gerenciamento de dependências e build
- **Cucumber**: Framework BDD para escrita de cenários em linguagem natural
- **Serenity BDD**: Framework de automação e relatórios
- **Rest-Assured**: Biblioteca para testes de API REST
- **Service Object Pattern**: Padrão de design para encapsular a lógica de interação com APIs

## Padrão Service Object

O padrão Service Object é uma abordagem para encapsular a lógica de interação com APIs em classes específicas, separando a lógica de negócio da implementação técnica. Principais características:

1. **Encapsulamento**: Cada Service Object encapsula a lógica de interação com um recurso específico da API
2. **Reutilização**: Os métodos dos Service Objects podem ser reutilizados em diferentes cenários de teste
3. **Manutenibilidade**: Alterações na API afetam apenas o Service Object correspondente
4. **Legibilidade**: Os steps do Cucumber ficam mais limpos e focados na lógica de negócio

## Como Executar os Testes

### Pré-requisitos

- Java 17 ou superior
- Maven 3.8 ou superior

### Comandos

Para executar todos os testes:

```bash
mvn clean verify
```

Para executar apenas os testes de smoke:

```bash
mvn clean verify -Dcucumber.filter.tags="@smoke"
```

Para executar apenas os testes de regressão:

```bash
mvn clean verify -Dcucumber.filter.tags="@regressao"
```

Para executar apenas os testes de usuário:

```bash
mvn clean verify -Dcucumber.filter.tags="@usuario"
```

## Relatórios

Após a execução dos testes, os relatórios do Serenity estarão disponíveis em:

```
target/site/serenity/index.html
```

## Boas Práticas Implementadas

1. **Separação de Responsabilidades**:
   - Service Objects: Encapsulam a lógica de interação com a API
   - Models: Representam os dados da API
   - Steps: Implementam os passos do Cucumber
   - Features: Descrevem os cenários de teste em linguagem natural

2. **Configuração Centralizada**:
   - Arquivo serenity.conf para configurações do projeto
   - Suporte a múltiplos ambientes (dev, qa, prod)

3. **Documentação**:
   - Javadoc em todas as classes e métodos
   - README.md com instruções detalhadas

4. **Tratamento de Erros**:
   - Validações adequadas nas respostas da API
   - Mensagens de erro descritivas

5. **Organização de Código**:
   - Estrutura de pacotes clara e organizada
   - Nomenclatura consistente

## Extensibilidade

Para adicionar novos testes:

1. Crie um novo arquivo .feature em src/test/resources/features/
2. Implemente os steps necessários em uma classe em src/test/java/br/com/tim/api/steps/
3. Se necessário, crie um novo Service Object em src/test/java/br/com/tim/api/services/
4. Se necessário, crie novos modelos de dados em src/test/java/br/com/tim/api/models/
5. Crie um runner para executar os novos testes em src/test/java/br/com/tim/api/runners/