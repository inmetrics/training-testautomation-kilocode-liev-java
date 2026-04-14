# Integração com Azure Test Plans

Este documento descreve como utilizar a integração dos testes automatizados com o Azure Test Plans, implementada utilizando o padrão de design Adapter (Gang of Four).

## Configuração

### 1. Configuração do arquivo `azure.properties`

Crie ou edite o arquivo `src/test/resources/azure.properties` com as seguintes configurações:

```properties
# Habilitar/desabilitar a integração
azure.integration.enabled=true

# Configurações da organização e projeto
azure.organization.url=https://dev.azure.com/sua-organizacao
azure.project.name=SeuProjeto
azure.project.id=12345678-1234-1234-1234-123456789012

# Credenciais de autenticação
azure.pat=seu-personal-access-token

# Configurações do Test Plan
azure.testplan.id=12345
azure.testsuite.id=67890

# Mapeamento de status de teste
azure.status.passed=Passed
azure.status.failed=Failed
azure.status.skipped=Not Applicable
azure.status.pending=Paused
```

### 2. Configuração do arquivo `serenity.conf`

Adicione as seguintes configurações ao arquivo `src/test/resources/serenity.conf`:

```hocon
azure {
  integration {
    enabled = true
    listeners = ["br.com.tim.api.azure.listener.AzureTestPlanListener"]
  }
}
```

## Uso

### Mapeamento de Casos de Teste

Para mapear um caso de teste do Serenity para um caso de teste do Azure Test Plans, adicione uma tag no formato `@TC12345` ao cenário de teste, onde `12345` é o ID do caso de teste no Azure Test Plans.

Exemplo:

```gherkin
@TC12345
Cenário: Verificar se o usuário pode fazer login com credenciais válidas
  Dado que o usuário está na página de login
  Quando o usuário insere credenciais válidas
  E clica no botão de login
  Então o usuário deve ser redirecionado para a página inicial
```

### Execução dos Testes

Para executar os testes com integração ao Azure Test Plans, utilize o runner `AzureIntegrationRunner`:

```bash
mvn clean verify -Dtest=AzureIntegrationRunner
```

Ou execute apenas os testes com a tag `@azure`:

```bash
mvn clean verify -Dcucumber.filter.tags="@azure"
```

## Arquitetura da Solução

A integração com o Azure Test Plans foi implementada utilizando o padrão de design Adapter (Gang of Four), que permite que interfaces incompatíveis trabalhem juntas. A arquitetura da solução é composta pelos seguintes componentes:

### Componentes Principais

1. **Interface TestResultReporter**: Define o contrato para relatório de resultados de testes.
   - Métodos: `initializeTestRun`, `reportTestResult`, `finalizeTestRun`, `isEnabled`

2. **Interface AzureTestPlanClient**: Define o contrato para comunicação com o Azure Test Plans.
   - Métodos: `createTestRun`, `updateTestResults`, `addAttachmentToTestResult`, `completeTestRun`, `getTestCaseById`

3. **AzureTestPlanClientImpl**: Implementação concreta do cliente Azure.
   - Responsável pela comunicação HTTP com a API do Azure Test Plans.

4. **AzureTestResultAdapter**: Implementa TestResultReporter e adapta para o AzureTestPlanClient.
   - Converte os resultados do Serenity para o formato do Azure Test Plans.
   - Utiliza o AzureTestPlanClient para enviar os resultados.

5. **AzureTestPlanService**: Serviço que utiliza o padrão Adapter.
   - Utiliza o TestResultReporter para reportar resultados.

6. **AzureTestPlanListener**: Listener do Serenity que captura eventos de teste.
   - Utiliza o AzureTestPlanService para reportar resultados.

### Diagrama de Classes

```
+-------------------+      +-------------------+
| TestResultReporter |<|--- | AzureResultAdapter |
+-------------------+      +-------------------+
                                    |
                                    | uses
                                    v
+-------------------+      +-------------------+
| AzureTestPlanClient |<|--- | AzureTestPlanClientImpl |
+-------------------+      +-------------------+
                                    ^
                                    |
                           +-------------------+
                           | AzureTestPlanService |
                           +-------------------+
                                    ^
                                    |
                           +-------------------+
                           | AzureTestPlanListener |
                           +-------------------+
```

## Funcionamento

1. Ao iniciar a execução dos testes, o `AzureTestPlanListener` é registrado no Serenity.
2. O listener utiliza o `AzureTestPlanService` para inicializar uma nova execução de testes.
3. O serviço utiliza o `AzureTestResultAdapter` (que implementa `TestResultReporter`) para criar a execução.
4. O adapter utiliza o `AzureTestPlanClientImpl` (que implementa `AzureTestPlanClient`) para comunicar com a API do Azure.
5. Para cada teste executado, o resultado é capturado pelo listener e enviado para o Azure Test Plans.
6. Screenshots e logs de erro são anexados aos resultados dos testes.
7. Ao finalizar a execução dos testes, a execução no Azure Test Plans é marcada como concluída.

## Personalização

### Implementando um Reporter Personalizado

Você pode criar sua própria implementação do `TestResultReporter` para integrar com outros sistemas:

```java
public class CustomTestResultReporter implements TestResultReporter {
    
    @Override
    public String initializeTestRun(String testRunName) {
        // Implementação personalizada
    }
    
    @Override
    public boolean reportTestResult(String testRunId, TestOutcome testOutcome) {
        // Implementação personalizada
    }
    
    @Override
    public boolean finalizeTestRun(String testRunId) {
        // Implementação personalizada
    }
    
    @Override
    public boolean isEnabled() {
        // Implementação personalizada
    }
}
```

### Implementando um Cliente Personalizado

Você pode criar sua própria implementação do `AzureTestPlanClient` para personalizar a comunicação com o Azure:

```java
public class CustomAzureClient implements AzureTestPlanClient {
    
    @Override
    public String createTestRun(TestRunDto testRun) {
        // Implementação personalizada
    }
    
    // Implementação dos demais métodos
}
```

### Adicionando Anexos Personalizados

Para adicionar anexos personalizados aos resultados dos testes, utilize o método `addAttachment` da classe `TestResultDto`:

```java
TestAttachmentDto attachment = new TestAttachmentDto();
attachment.setFileName("relatorio.pdf");
attachment.setContentType("application/pdf");
attachment.setDescription("Relatório de teste");
attachment.setBase64Content(Base64.getEncoder().encodeToString(fileContent));
attachment.setAttachmentType(AttachmentType.REPORT);

testResult.addAttachment(attachment);
```

### Personalizando o Mapeamento de Resultados

Para personalizar o mapeamento de resultados, edite o método `mapTestResult` na classe `AzureTestResultMapper`.

### Utilizando o Padrão Adapter

O padrão Adapter implementado permite que você:

1. Substitua facilmente a implementação do cliente Azure sem afetar o restante do código
2. Crie adaptadores para outros sistemas de gerenciamento de testes
3. Teste a integração de forma isolada usando mocks
4. Estenda a funcionalidade adicionando novos adaptadores

Exemplo de uso com um reporter personalizado:

```java
// Criar um reporter personalizado
TestResultReporter customReporter = new CustomTestResultReporter();

// Criar um serviço com o reporter personalizado
AzureTestPlanService service = new AzureTestPlanService(customReporter);

// Registrar o listener com o serviço personalizado
AzureTestPlanListener.registerListener(service);
```