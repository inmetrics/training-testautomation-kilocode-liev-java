# Demonstração KiloCode - Automação de Testes

Este repositório contém exemplos práticos para demonstrar as capacidades do KiloCode na automação de testes, comparando sua eficiência com o uso de IA por chat web.

## Sumário

- [Introdução](#introdução)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Configuração do Ambiente](#configuração-do-ambiente)
- [Casos de Uso](#casos-de-uso)
  - [Caso 1: Criação de Page Object e Steps](#caso-1-criação-de-page-object-e-steps)
  - [Caso 2: Criação de Page Object Massivo](#caso-2-criação-de-page-object-massivo)
  - [Caso 3: Refatoração de Código](#caso-3-refatoração-de-código)
  - [Caso 4: Extração de HTML de Fluxo de Compra](#caso-4-extração-de-html-de-fluxo-de-compra)
  - [Caso 5: Refatoração de Identificador Quebrado](#caso-5-refatoração-de-identificador-quebrado)
  - [Caso 6: Depuração de Erros em Testes](#caso-6-depuração-de-erros-em-testes)
  - [Caso 7: Geração Automática de Documentação](#caso-7-geração-automática-de-documentação)
  - [Caso 8: Geração de Testes de API via Swagger](#caso-8-geração-de-testes-de-api-via-swagger)
  - [Caso 9: Planejamento de Suites de Testes de API](#caso-9-planejamento-de-suites-de-testes-de-api)
  - [Caso 10: Integração com Azure Test Plans](#caso-10-integração-com-azure-test-plans)
- [Documentação Completa](#documentação-completa)

## Introdução

Este projeto apresenta uma comparação entre o uso do KiloCode e o uso de IA por chat web para tarefas comuns de automação de testes, destacando a eficiência e as vantagens do KiloCode no contexto de desenvolvimento de automação.

## Tecnologias Utilizadas

| Tecnologia/Biblioteca | Versão | Descrição |
|----------------------|--------|-----------|
| KiloCode | 2.0 | Assistente de IA para desenvolvimento e automação de testes |
| Visual Studio Code | 1.85+ | IDE utilizada para integração com KiloCode |
| Liev | n/a | Gateway de LLMs |
| Java | 11 | Linguagem de programação principal |
| Maven | 3.8.6 | Gerenciador de dependências e build |
| Selenium | 4.8.3 | Framework para automação de navegadores web |
| Serenity BDD | 3.6.12 | Framework para automação de testes BDD |
| Cucumber | 7.11.1 | Framework para desenvolvimento orientado a comportamento (BDD) |
| REST Assured | 5.3.0 | Biblioteca para testes de API REST |
| JUnit | 5.9.2 | Framework para testes unitários |
| Lombok | 1.18.26 | Biblioteca para redução de código boilerplate |
| Jackson | 2.14.2 | Biblioteca para processamento de JSON |
| Azure DevOps SDK | 7.1.0 | SDK para integração com Azure DevOps |

## Configuração do Ambiente

### Pré-requisitos

- Java JDK 11 ou superior
- Maven 3.6 ou superior
- Git
- IDE de sua preferência (recomendado: IntelliJ IDEA ou Eclipse)
- Navegadores web (Chrome, Firefox) para testes de interface

### Clonando o Repositório

```bash
# Clone o repositório
git clone https://github.com/seu-usuario/kilocode-demo.git

# Entre no diretório do projeto
cd kilocode-demo
```

### Configurando os Subprojetos

Cada caso de uso está organizado em um subprojeto separado. Para configurar e executar um caso específico:

1. **Caso 1 - Criação de Page Object e Steps**:
   ```bash
   cd Caso1_PageObject
   mvn clean install
   ```

2. **Caso 2 - Criação de Page Object Massivo**:
   ```bash
   cd Caso2_PageObject_massivo
   mvn clean install
   ```

3. **Caso 3 - Refatoração de Código**:
   ```bash
   cd Caso3_Refatoracao
   mvn clean install
   ```

4. **Caso 4 - Extração de HTML de Fluxo de Compra**:
   ```bash
   cd Caso4_obterhtml
   # Este caso não requer build Maven, apenas execução via KiloCode
   ```

5. **Caso 5 - Refatoração de Identificador Quebrado**:
   ```bash
   cd Caso5_refatoracao_tela
   mvn clean install
   ```

6. **Caso 6 - Depuração de Erros em Testes**:
   ```bash
   cd Caso6_Debug
   mvn clean install
   ```

7. **Caso 7 - Geração Automática de Documentação**:
   ```bash
   cd Caso7_DocUtils
   # Este caso não requer build Maven, apenas execução via KiloCode
   ```

8. **Caso 8 - Geração de Testes de API via Swagger**:
   ```bash
   cd Caso8_ServiceObject
   mvn clean install
   ```

9. **Caso 9 - Planejamento de Suites de Testes de API**:
   ```bash
   cd Caso9_CriarSuites
   mvn clean install
   ```

10. **Caso 10 - Integração com Azure Test Plans**:
    ```bash
    cd Caso10_IntegracaoAzure
    mvn clean install
    ```

### Configurações Específicas

- **Caso 8 (Testes de API)**: É necessário configurar o arquivo `config.properties` com as credenciais de acesso à API.
- **Caso 10 (Azure Test Plans)**: Configure o arquivo `azure.properties` com suas credenciais do Azure DevOps.

## Casos de Uso

### Caso 1: Criação de Page Object e Steps

**Descrição:** Este caso de uso demonstra a criação de um Page Object para uma tela de "Cadastro de Produto" que contém campos para nome, SKU, preço e um botão de salvar, além da criação de uma classe de steps do Cucumber para interagir com o Page Object e refatoração do código criado.

**Objetivo:** Demonstrar como o KiloCode é mais eficiente que o uso de IA por chat web para a criação de Page Objects em projetos de automação de testes e para implementação de Steps.

**Vantagens do KiloCode:**
- Tempo gasto: KiloCode gera o arquivo pronto em uma única operação
- Qualidade do código: Gera código mais limpo, com imports corretos
- Contexto: Tem acesso ao contexto completo do projeto
- Produtividade: Elimina a troca de contexto entre IDE e navegador
- Precisão: Reduz erros ao gerar imports corretos e seguir a estrutura do projeto

### Caso 2: Criação de Page Object Massivo

**Descrição:** Este caso de uso aborda a criação de vários Page Objects de uma única vez para várias telas de um site.

**Objetivo:** Demonstrar como o KiloCode é mais eficiente que o uso de IA por chat web para a criação de múltiplos Page Objects em projetos de automação de testes.

**Vantagens do KiloCode:**
- Tempo gasto: KiloCode gera múltiplos arquivos prontos em uma única operação
- Qualidade do código: Gera código mais limpo, com imports corretos
- Contexto: Tem acesso ao contexto completo do projeto
- Produtividade: Elimina a troca de contexto entre IDE e navegador
- Precisão: Reduz erros ao gerar imports corretos e seguir a estrutura do projeto

### Caso 3: Refatoração de Código

**Descrição:** Este caso de uso demonstra a refatoração de um método que está em uma classe Page Object para uma classe de utilidades, permitindo sua reutilização em várias partes do projeto.

**Objetivo:** Demonstrar como o KiloCode é mais eficiente que o uso de IA por chat web para refatorar código, movendo métodos para classes utilitárias e atualizando todas as referências.

**Vantagens do KiloCode:**
- Contexto: Entende a estrutura completa do projeto e todas as dependências entre classes
- Precisão: Identifica e atualiza todas as referências ao método refatorado
- Produtividade: Realiza a refatoração completa em uma única operação
- Consistência: Mantém o estilo e padrões do projeto durante a refatoração
- Segurança: Reduz o risco de erros de refatoração que poderiam quebrar o código

### Caso 4: Extração de HTML de Fluxo de Compra

**Descrição:** Este caso de uso aborda a navegação automatizada por um site de e-commerce para extrair o HTML de todas as páginas do fluxo de compra, desde o login até a confirmação do pedido.

**Objetivo:** Demonstrar como o KiloCode é mais eficiente que o uso de IA por chat web para automatizar a navegação em sites e extrair dados estruturados para uso em testes.

**Vantagens do KiloCode:**
- Automação: Executa todo o processo automaticamente
- Produtividade: Elimina a necessidade de navegação manual e extração manual de HTML
- Precisão: Extrai o HTML exato de cada página, incluindo estados dinâmicos após interações
- Consistência: Nomeia e organiza os arquivos de forma consistente
- Integração: Cria os arquivos diretamente no projeto, sem necessidade de transferência manual

### Caso 5: Refatoração de Identificador Quebrado

**Descrição:** Este caso de uso aborda a correção de uma classe Page Object que representa o detalhe de um produto, onde um dos identificadores de um dos elementos dessa página está incorreto, causando falha nos testes.

**Objetivo:** Demonstrar como o KiloCode é mais eficiente que o uso de IA por chat web para identificar e corrigir automaticamente um identificador incorreto em um Page Object.

**Vantagens do KiloCode:**
- Automação: Executa todo o processo automaticamente
- Produtividade: Elimina múltiplas etapas manuais e navegação entre diferentes ferramentas
- Precisão: Identifica com precisão o seletor correto analisando o DOM da página
- Documentação: Gera automaticamente um relatório detalhado das alterações realizadas
- Integração: Executa os testes, faz as correções e valida as alterações em um único fluxo

### Caso 6: Depuração de Erros em Testes

**Descrição:** Este caso de uso aborda a identificação e correção de erros comuns em testes automatizados que causam falhas nos testes, mas cuja causa raiz não é óbvia pela mensagem de erro.

**Objetivo:** Demonstrar como o KiloCode é mais eficiente que o uso de IA por chat web para identificar, diagnosticar e corrigir erros em testes automatizados.

**Vantagens do KiloCode:**
- Análise contextual: Analisa todo o projeto para entender o contexto completo do erro
- Identificação de problemas: Identifica múltiplos problemas relacionados, não apenas o sintoma visível
- Correção abrangente: Corrige todos os problemas encontrados, não apenas o que causa o erro imediato
- Explicação detalhada: Explica cada problema e sua solução, ajudando o desenvolvedor a aprender
- Eficiência: Reduz significativamente o tempo de depuração e correção de erros

### Caso 7: Geração Automática de Documentação

**Descrição:** Este caso de uso aborda a geração automática de documentação técnica para classes utilitárias de um projeto, criando um arquivo markdown bem estruturado com descrições detalhadas de classes, métodos, parâmetros e exemplos de uso.

**Objetivo:** Demonstrar como o KiloCode é mais eficiente que o uso de IA por chat web para gerar documentação técnica detalhada e estruturada a partir do código-fonte.

**Vantagens do KiloCode:**
- Desenvolvimento: Elimina a necessidade de desenvolver código para extrair conteúdo e processar respostas da API
- Tempo gasto: Gera o documento completo em uma única operação
- Consistência: Mantém o mesmo estilo e nível de detalhe para todas as classes documentadas
- Completude: Analisa todas as classes relacionadas e suas interdependências automaticamente
- Estrutura: Gera automaticamente um sumário com links internos para navegação fácil
- Manutenção: Pode facilmente regenerar a documentação quando o código é atualizado

### Caso 8: Geração de Testes de API via Swagger

**Descrição:** Este caso de uso aborda a geração automática de casos de testes para API com base na documentação Swagger, incluindo a criação de toda a estrutura necessária (features, steps, services) seguindo o padrão de projeto Service Object.

**Objetivo:** Demonstrar como o KiloCode é mais eficiente que o uso de IA por chat web para gerar testes de API completos a partir de documentação Swagger.

**Vantagens do KiloCode:**
- Análise contextual: Analisa a documentação Swagger e entende a estrutura da API
- Geração completa: Gera toda a estrutura de testes em uma única operação
- Validação: Executa os testes e identifica problemas automaticamente
- Correção inteligente: Implementa lógica avançada como autenticação dinâmica
- Eficiência: Reduz significativamente o tempo de criação e manutenção de testes de API
- Cobertura: Gera casos de teste para diferentes cenários e variações

### Caso 9: Planejamento de Suites de Testes de API

**Descrição:** Este caso de uso aborda o planejamento de novas suites de testes de API para integração entre diferentes endpoints, considerando os testes unitários já existentes.

**Objetivo:** Demonstrar como o KiloCode é mais eficiente que o uso de IA por chat web para planejar e estruturar suites de testes de API complexas.

**Vantagens do KiloCode:**
- Análise contextual: Analisa todo o projeto para entender o contexto completo e as relações entre endpoints
- Planejamento abrangente: Gera um plano detalhado considerando diferentes tipos de testes e validações
- Visualização: Fornece diagramas e visualizações para facilitar a compreensão do plano
- Exemplos práticos: Fornece exemplos concretos de implementação para cada tipo de teste
- Organização: Propõe uma estrutura organizada com tags e runners específicos
- Documentação: Gera documentação detalhada e bem estruturada para o plano

### Caso 10: Integração com Azure Test Plans

**Descrição:** Este caso de uso aborda a implementação de uma integração entre os resultados de testes automatizados e o Azure Test Plans, utilizando o padrão de design Adapter (Gang of Four).

**Objetivo:** Demonstrar como o KiloCode é mais eficiente que o uso de IA por chat web para implementar uma integração complexa entre sistemas, aplicando padrões de design e boas práticas de arquitetura de software.

**Vantagens do KiloCode:**
- Arquitetura: Implementa uma solução seguindo o padrão de design Adapter
- Extensibilidade: A solução permite fácil extensão para outros sistemas de gerenciamento de testes
- Testabilidade: A arquitetura implementada facilita a criação de testes unitários com mocks
- Documentação: Gera documentação detalhada e bem estruturada sobre a integração
- Configuração: Implementa um sistema de configuração flexível via arquivos de propriedades
- Tempo: Reduz significativamente o tempo necessário para implementar uma integração complexa

## Documentação Completa

Para uma documentação mais detalhada sobre cada caso de uso, incluindo prompts utilizados, requisitos, roteiros e comparações detalhadas, consulte o [Guia de Demonstração KiloCode](guia_demonstracao_kilocode.md).