# Plano de Suites de Testes de API para Integração

## 1. Estrutura Base para as Novas Suites de Testes de Integração

### 1.1. Organização de Diretórios

```
src/test/
├── java/
│   └── br/
│       └── com/
│           └── tim/
│               └── api/
│                   ├── integration/
│                   │   ├── flows/           # Fluxos de negócio completos
│                   │   │   ├── runners/     # Runners para fluxos de negócio
│                   │   │   └── steps/       # Steps para fluxos de negócio
│                   │   └── scenarios/       # Cenários específicos de integração
│                   │       ├── runners/     # Runners para cenários específicos
│                   │       └── steps/       # Steps para cenários específicos
│                   └── validation/
│                       ├── consistency/     # Validações de consistência de dados
│                       ├── performance/     # Validações de performance
│                       └── security/        # Validações de segurança
└── resources/
    └── features/
        └── integration/
            ├── flows/                       # Features para fluxos de negócio
            └── scenarios/                   # Features para cenários específicos
```

### 1.2. Configuração de Ambiente

- Atualizar o arquivo `serenity.conf` para incluir configurações específicas para testes de integração
- Criar perfis de execução no `pom.xml` para diferentes tipos de testes de integração

## 2. Suites de Testes Baseadas em Fluxos de Negócio Completos

### 2.1. Fluxo de Compra Completo

**Feature:** `integration/flows/fluxo_compra_completo.feature`

```gherkin
# language: pt
# encoding: UTF-8

@integracao @fluxo @compra
Funcionalidade: Fluxo de compra completo
  Como um usuário do sistema
  Eu quero realizar um fluxo de compra completo
  Para validar a integração entre as diferentes APIs

  Contexto:
    Dado que possuo um token de autenticação válido

  @smoke @regressao
  Cenário: Realizar fluxo de compra completo com sucesso
    # Cadastro de usuário
    Dado que possuo dados para cadastro de um novo usuário
    E cadastro esse usuário com sucesso
    E realizo login com as credenciais do usuário cadastrado
    
    # Busca de produtos
    Quando busco todos os produtos disponíveis
    E seleciono um produto disponível em estoque
    
    # Criação de carrinho
    E adiciono o produto selecionado ao carrinho
    Então o produto deve ser adicionado ao carrinho com sucesso
    
    # Finalização da compra
    Quando concluo a compra
    Então a compra deve ser finalizada com sucesso
    E o carrinho deve ser excluído
    E o estoque do produto deve ser atualizado
```

### 2.2. Fluxo de Gerenciamento de Produtos

**Feature:** `integration/flows/fluxo_gerenciamento_produtos.feature`

```gherkin
# language: pt
# encoding: UTF-8

@integracao @fluxo @produtos
Funcionalidade: Fluxo de gerenciamento de produtos
  Como um administrador do sistema
  Eu quero gerenciar produtos
  Para validar a integração entre as diferentes APIs

  Contexto:
    Dado que possuo um token de autenticação válido como administrador

  @regressao
  Cenário: Realizar fluxo de gerenciamento de produtos com sucesso
    # Cadastro de produto
    Dado que possuo dados para cadastro de um novo produto
    Quando cadastro o produto
    Então o produto deve ser cadastrado com sucesso
    
    # Atualização de produto
    Quando atualizo os dados do produto cadastrado
    Então o produto deve ser atualizado com sucesso
    
    # Verificação em carrinho
    Dado que possuo um usuário comum cadastrado
    E realizo login com as credenciais do usuário comum
    Quando adiciono o produto atualizado ao carrinho
    Então o produto deve ser adicionado ao carrinho com sucesso
    E os dados do produto no carrinho devem corresponder aos dados atualizados
    
    # Exclusão de produto (após remover do carrinho)
    Dado que realizo login com as credenciais de administrador
    E que o produto não está em nenhum carrinho
    Quando excluo o produto
    Então o produto deve ser excluído com sucesso
```

### 2.3. Fluxo de Gerenciamento de Usuários

**Feature:** `integration/flows/fluxo_gerenciamento_usuarios.feature`

```gherkin
# language: pt
# encoding: UTF-8

@integracao @fluxo @usuarios
Funcionalidade: Fluxo de gerenciamento de usuários
  Como um administrador do sistema
  Eu quero gerenciar usuários
  Para validar a integração entre as diferentes APIs

  Contexto:
    Dado que possuo um token de autenticação válido como administrador

  @regressao
  Cenário: Realizar fluxo de gerenciamento de usuários com sucesso
    # Cadastro de usuário
    Dado que possuo dados para cadastro de um novo usuário
    Quando cadastro o usuário
    Então o usuário deve ser cadastrado com sucesso
    
    # Login com o usuário
    Quando realizo login com as credenciais do usuário cadastrado
    Então o login deve ser realizado com sucesso
    
    # Criação de carrinho para o usuário
    Dado que existem produtos disponíveis em estoque
    Quando adiciono um produto ao carrinho do usuário
    Então o produto deve ser adicionado ao carrinho com sucesso
    
    # Tentativa de exclusão de usuário com carrinho
    Dado que realizo login com as credenciais de administrador
    Quando tento excluir o usuário que possui carrinho
    Então a exclusão deve falhar com a mensagem "Não é permitido excluir usuário com carrinho cadastrado"
    
    # Exclusão do carrinho e depois do usuário
    Dado que realizo login com as credenciais do usuário cadastrado
    Quando cancelo a compra
    E realizo login com as credenciais de administrador
    E excluo o usuário
    Então o usuário deve ser excluído com sucesso
```

## 3. Suites de Testes Baseadas em Cenários Específicos de Integração

### 3.1. Integração entre Login e Carrinho

**Feature:** `integration/scenarios/integracao_login_carrinho.feature`

```gherkin
# language: pt
# encoding: UTF-8

@integracao @cenario @login @carrinho
Funcionalidade: Integração entre Login e Carrinho
  Como um usuário do sistema
  Eu quero validar a integração entre login e carrinho
  Para garantir que as operações de carrinho estão vinculadas ao usuário logado

  @smoke @regressao
  Cenário: Verificar que o carrinho está associado ao usuário logado
    # Cadastro e login do primeiro usuário
    Dado que cadastro um novo usuário "Usuario1"
    E realizo login com as credenciais do "Usuario1"
    E adiciono um produto ao carrinho
    
    # Cadastro e login do segundo usuário
    Quando cadastro um novo usuário "Usuario2"
    E realizo login com as credenciais do "Usuario2"
    E busco o carrinho do usuário atual
    
    # Verificação
    Então não deve existir carrinho para o usuário atual
    
    # Verificação do primeiro usuário
    Quando realizo login com as credenciais do "Usuario1"
    E busco o carrinho do usuário atual
    Então o carrinho deve conter o produto adicionado anteriormente
```

### 3.2. Integração entre Produtos e Carrinho

**Feature:** `integration/scenarios/integracao_produtos_carrinho.feature`

```gherkin
# language: pt
# encoding: UTF-8

@integracao @cenario @produtos @carrinho
Funcionalidade: Integração entre Produtos e Carrinho
  Como um usuário do sistema
  Eu quero validar a integração entre produtos e carrinho
  Para garantir a consistência dos dados entre essas APIs

  @regressao
  Cenário: Verificar que alterações em produtos refletem no carrinho
    # Cadastro de produto como administrador
    Dado que estou autenticado como administrador
    E que cadastro um novo produto com nome "Produto Teste" e preço 100
    
    # Adição do produto ao carrinho como usuário comum
    Dado que estou autenticado como usuário comum
    E adiciono o produto "Produto Teste" ao carrinho
    
    # Alteração do produto como administrador
    Dado que estou autenticado como administrador
    Quando altero o preço do produto "Produto Teste" para 150
    
    # Verificação do carrinho como usuário comum
    Dado que estou autenticado como usuário comum
    Quando busco o carrinho do usuário atual
    Então o produto "Produto Teste" no carrinho deve ter o preço atualizado de 150
```

### 3.3. Integração entre Usuários e Produtos

**Feature:** `integration/scenarios/integracao_usuarios_produtos.feature`

```gherkin
# language: pt
# encoding: UTF-8

@integracao @cenario @usuarios @produtos
Funcionalidade: Integração entre Usuários e Produtos
  Como um administrador do sistema
  Eu quero validar a integração entre usuários e produtos
  Para garantir que as permissões estão sendo aplicadas corretamente

  @regressao
  Cenário: Verificar permissões de usuários para operações de produtos
    # Cadastro e login de usuário comum
    Dado que cadastro um novo usuário comum
    E realizo login com as credenciais do usuário comum
    
    # Tentativa de operações restritas
    Quando tento cadastrar um novo produto
    Então a operação deve ser negada com código 403
    
    Quando tento atualizar um produto existente
    Então a operação deve ser negada com código 403
    
    Quando tento excluir um produto existente
    Então a operação deve ser negada com código 403
    
    # Verificação com administrador
    Dado que realizo login como administrador
    Quando tento cadastrar um novo produto
    Então a operação deve ser permitida com código 201
```

## 4. Validações de Consistência de Dados entre Diferentes Endpoints

### 4.1. Validação de Consistência entre Produtos e Carrinhos

- Implementar validações que garantam que os dados de produtos nos carrinhos estão consistentes com os dados na API de produtos
- Verificar se alterações em produtos são refletidas corretamente nos carrinhos existentes
- Validar que a exclusão de produtos não afeta carrinhos existentes de forma inesperada

### 4.2. Validação de Consistência entre Usuários e Carrinhos

- Implementar validações que garantam que os carrinhos estão corretamente associados aos usuários
- Verificar se a exclusão de usuários trata corretamente os carrinhos associados
- Validar que as operações de carrinho respeitam as permissões dos usuários

## 5. Validações de Performance em Fluxos Completos

### 5.1. Métricas de Performance

- Implementar medição de tempo de resposta para cada etapa dos fluxos completos
- Definir limites aceitáveis de tempo de resposta para cada operação
- Criar relatórios de performance para identificar gargalos

### 5.2. Cenários de Carga

- Implementar testes que simulem múltiplos usuários realizando fluxos completos simultaneamente
- Verificar o comportamento da API sob carga moderada
- Identificar pontos de falha sob carga elevada

## 6. Validações de Segurança e Autorização em Fluxos Integrados

### 6.1. Validação de Tokens

- Implementar testes que verifiquem a validade e expiração de tokens
- Validar que operações restritas não podem ser realizadas com tokens inválidos ou expirados
- Verificar o comportamento da API quando tokens são manipulados

### 6.2. Validação de Permissões

- Implementar testes que verifiquem as permissões de diferentes tipos de usuários
- Validar que usuários comuns não podem realizar operações administrativas
- Verificar que administradores têm acesso a todas as funcionalidades

### 6.3. Validação de Dados Sensíveis

- Implementar testes que verifiquem a proteção de dados sensíveis
- Validar que senhas e informações pessoais não são expostas nas respostas da API
- Verificar a segurança das comunicações (HTTPS, etc.)

## 7. Runners Específicos para Cada Suite de Testes

### 7.1. Runner para Fluxos de Negócio

```java
package br.com.tim.api.integration.flows.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/integration/flows",
        glue = {"br.com.tim.api.steps", "br.com.tim.api.integration.flows.steps"},
        plugin = {"pretty", "html:target/cucumber-reports/integration-flows-report.html"},
        tags = "@fluxo"
)
public class FlowsIntegrationRunner {
}
```

### 7.2. Runner para Cenários Específicos

```java
package br.com.tim.api.integration.scenarios.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/integration/scenarios",
        glue = {"br.com.tim.api.steps", "br.com.tim.api.integration.scenarios.steps"},
        plugin = {"pretty", "html:target/cucumber-reports/integration-scenarios-report.html"},
        tags = "@cenario"
)
public class ScenariosIntegrationRunner {
}
```

### 7.3. Runner para Testes de Smoke

```java
package br.com.tim.api.integration.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/integration",
        glue = {"br.com.tim.api.steps", "br.com.tim.api.integration"},
        plugin = {"pretty", "html:target/cucumber-reports/integration-smoke-report.html"},
        tags = "@integracao and @smoke"
)
public class SmokeIntegrationRunner {
}
```

### 7.4. Runner para Testes de Regressão

```java
package br.com.tim.api.integration.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features/integration",
        glue = {"br.com.tim.api.steps", "br.com.tim.api.integration"},
        plugin = {"pretty", "html:target/cucumber-reports/integration-regression-report.html"},
        tags = "@integracao and @regressao"
)
public class RegressionIntegrationRunner {
}
```

## 8. Tags para Organização e Execução Seletiva dos Testes

### 8.1. Tags de Tipo de Teste

- `@integracao`: Todos os testes de integração
- `@fluxo`: Testes baseados em fluxos de negócio completos
- `@cenario`: Testes baseados em cenários específicos de integração

### 8.2. Tags de Funcionalidade

- `@usuarios`: Testes relacionados a usuários
- `@produtos`: Testes relacionados a produtos
- `@carrinho`: Testes relacionados a carrinhos
- `@login`: Testes relacionados a login/autenticação

### 8.3. Tags de Criticidade

- `@smoke`: Testes críticos que devem ser executados em todas as builds
- `@regressao`: Testes completos para execução em ciclos de regressão
- `@performance`: Testes específicos de performance
- `@seguranca`: Testes específicos de segurança

### 8.4. Exemplos de Combinações de Tags

- `@integracao and @smoke`: Testes de integração críticos
- `@fluxo and @carrinho`: Testes de fluxos completos relacionados a carrinhos
- `@cenario and @seguranca`: Testes de cenários específicos relacionados a segurança

## 9. Documentação das Novas Suites de Testes

### 9.1. Estrutura da Documentação

- Visão geral das suites de testes de integração
- Descrição dos fluxos de negócio implementados
- Descrição dos cenários específicos de integração
- Guia para execução dos testes
- Guia para interpretação dos resultados
- Guia para manutenção e extensão dos testes

### 9.2. Relatórios Personalizados

- Configurar relatórios Serenity para destacar métricas de integração
- Criar dashboards específicos para visualização de resultados de testes de integração
- Implementar relatórios de performance e segurança

### 9.3. Integração com CI/CD

- Configurar pipelines específicos para testes de integração
- Definir gates de qualidade baseados nos resultados dos testes
- Implementar notificações automáticas para falhas em testes críticos