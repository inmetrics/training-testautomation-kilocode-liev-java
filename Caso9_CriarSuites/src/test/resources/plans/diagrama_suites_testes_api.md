# Diagramas de Suites de Testes de API para Integração

## Estrutura das Suites de Testes

```mermaid
graph TD
    A[Suites de Testes de API] --> B[Testes Unitários Existentes]
    A --> C[Novas Suites de Integração]
    
    B --> B1[Login]
    B --> B2[Usuários]
    B --> B3[Produtos]
    B --> B4[Carrinhos]
    
    C --> C1[Fluxos de Negócio]
    C --> C2[Cenários Específicos]
    C --> C3[Validações Especiais]
    
    C1 --> C1A[Fluxo de Compra Completo]
    C1 --> C1B[Fluxo de Gerenciamento de Produtos]
    C1 --> C1C[Fluxo de Gerenciamento de Usuários]
    
    C2 --> C2A[Integração Login-Carrinho]
    C2 --> C2B[Integração Produtos-Carrinho]
    C2 --> C2C[Integração Usuários-Produtos]
    
    C3 --> C3A[Validações de Consistência]
    C3 --> C3B[Validações de Performance]
    C3 --> C3C[Validações de Segurança]
```

## Fluxo de Compra Completo

```mermaid
sequenceDiagram
    participant U as Usuário
    participant UA as API de Usuários
    participant LA as API de Login
    participant PA as API de Produtos
    participant CA as API de Carrinhos
    
    U->>UA: Cadastrar usuário
    UA-->>U: Usuário cadastrado
    
    U->>LA: Realizar login
    LA-->>U: Token de autenticação
    
    U->>PA: Buscar produtos
    PA-->>U: Lista de produtos
    
    U->>CA: Criar carrinho com produto
    CA-->>U: Carrinho criado
    
    U->>CA: Finalizar compra
    CA-->>U: Compra finalizada
    CA->>PA: Atualizar estoque
```

## Fluxo de Gerenciamento de Produtos

```mermaid
sequenceDiagram
    participant A as Administrador
    participant U as Usuário Comum
    participant LA as API de Login
    participant PA as API de Produtos
    participant CA as API de Carrinhos
    
    A->>LA: Login como admin
    LA-->>A: Token de admin
    
    A->>PA: Cadastrar produto
    PA-->>A: Produto cadastrado
    
    A->>PA: Atualizar produto
    PA-->>A: Produto atualizado
    
    U->>LA: Login como usuário
    LA-->>U: Token de usuário
    
    U->>CA: Adicionar produto ao carrinho
    CA-->>U: Produto adicionado
    
    U->>CA: Verificar dados do produto
    CA-->>U: Dados atualizados do produto
    
    A->>PA: Excluir produto
    PA-->>A: Erro - produto em carrinho
    
    U->>CA: Remover produto do carrinho
    CA-->>U: Produto removido
    
    A->>PA: Excluir produto
    PA-->>A: Produto excluído
```

## Validações de Consistência

```mermaid
graph TD
    A[Validações de Consistência] --> B[Entre Produtos e Carrinhos]
    A --> C[Entre Usuários e Carrinhos]
    
    B --> B1[Verificar dados de produtos nos carrinhos]
    B --> B2[Verificar reflexo de alterações de produtos]
    B --> B3[Verificar impacto de exclusão de produtos]
    
    C --> C1[Verificar associação de carrinhos a usuários]
    C --> C2[Verificar tratamento de carrinhos na exclusão de usuários]
    C --> C3[Verificar permissões de usuários em operações de carrinho]
```

## Organização de Tags

```mermaid
graph TD
    A[Tags] --> B[Tipo de Teste]
    A --> C[Funcionalidade]
    A --> D[Criticidade]
    
    B --> B1[@integracao]
    B --> B2[@fluxo]
    B --> B3[@cenario]
    
    C --> C1[@usuarios]
    C --> C2[@produtos]
    C --> C3[@carrinho]
    C --> C4[@login]
    
    D --> D1[@smoke]
    D --> D2[@regressao]
    D --> D3[@performance]
    D --> D4[@seguranca]
    
    E[Exemplos de Combinações] --> E1[@integracao and @smoke]
    E --> E2[@fluxo and @carrinho]
    E --> E3[@cenario and @seguranca]
```

## Estrutura de Diretórios

```mermaid
graph TD
    A[src/test] --> B[java]
    A --> C[resources]
    
    B --> D[br.com.tim.api]
    D --> D1[integration]
    D1 --> D1A[flows]
    D1 --> D1B[scenarios]
    D --> D2[validation]
    D2 --> D2A[consistency]
    D2 --> D2B[performance]
    D2 --> D2C[security]
    
    C --> E[features]
    E --> E1[integration]
    E1 --> E1A[flows]
    E1 --> E1B[scenarios]