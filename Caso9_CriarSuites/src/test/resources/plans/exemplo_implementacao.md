# Exemplo de Implementação de Testes de Integração

## Exemplo de Steps para Fluxo de Compra Completo

Abaixo está um exemplo de como seria a implementação dos steps para o fluxo de compra completo:

```java
package br.com.tim.api.integration.flows.steps;

import br.com.tim.api.models.*;
import br.com.tim.api.services.*;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Então;
import io.cucumber.java.pt.E;
import net.thucydides.core.annotations.Steps;
import org.junit.Assert;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FluxoCompraSteps {

    @Steps
    private UsuarioService usuarioService;

    @Steps
    private LoginService loginService;

    @Steps
    private ProdutoService produtoService;

    @Steps
    private CarrinhoService carrinhoService;

    private Usuario usuario;
    private String token;
    private List<Produto> produtos;
    private Produto produtoSelecionado;
    private Carrinho carrinho;
    private int quantidadeOriginal;

    // Métricas de performance
    private long tempoInicio;
    private Map<String, Long> temposOperacoes = new HashMap<>();

    @Dado("que possuo dados para cadastro de um novo usuário")
    public void quePossuoDadosParaCadastroDeUmNovoUsuario() {
        usuario = new Usuario();
        usuario.setNome("Usuário Teste " + System.currentTimeMillis());
        usuario.setEmail("usuario." + System.currentTimeMillis() + "@qa.com");
        usuario.setPassword("teste123");
        usuario.setAdministrador("false");
    }

    @E("cadastro esse usuário com sucesso")
    public void cadastroEsseUsuarioComSucesso() {
        tempoInicio = System.currentTimeMillis();
        usuarioService.cadastrarUsuario(usuario);
        temposOperacoes.put("cadastroUsuario", System.currentTimeMillis() - tempoInicio);
        
        Assert.assertEquals("Cadastro realizado com sucesso", usuarioService.getResponseMessage().getMessage());
        Assert.assertEquals(201, usuarioService.getStatusCode());
        usuario.setId(usuarioService.getResponseMessage().getId());
    }

    @E("realizo login com as credenciais do usuário cadastrado")
    public void realizoLoginComAsCredenciaisDoUsuarioCadastrado() {
        Login login = new Login();
        login.setEmail(usuario.getEmail());
        login.setPassword(usuario.getPassword());
        
        tempoInicio = System.currentTimeMillis();
        loginService.realizarLogin(login);
        temposOperacoes.put("login", System.currentTimeMillis() - tempoInicio);
        
        Assert.assertEquals("Login realizado com sucesso", loginService.getResponseMessage().getMessage());
        Assert.assertEquals(200, loginService.getStatusCode());
        token = loginService.getLoginResponse().getAuthorization();
    }

    @Quando("busco todos os produtos disponíveis")
    public void buscoTodosProdutosDisponiveis() {
        tempoInicio = System.currentTimeMillis();
        produtoService.buscarTodosProdutos();
        temposOperacoes.put("buscarProdutos", System.currentTimeMillis() - tempoInicio);
        
        Assert.assertEquals(200, produtoService.getStatusCode());
        produtos = produtoService.getProdutosResponse().getProdutos();
        Assert.assertFalse("Lista de produtos não deve estar vazia", produtos.isEmpty());
    }

    @E("seleciono um produto disponível em estoque")
    public void selecionoUmProdutoDisponivelEmEstoque() {
        // Encontrar um produto com estoque disponível
        for (Produto produto : produtos) {
            if (produto.getQuantidade() > 0) {
                produtoSelecionado = produto;
                quantidadeOriginal = produto.getQuantidade();
                break;
            }
        }
        Assert.assertNotNull("Deve existir pelo menos um produto com estoque disponível", produtoSelecionado);
    }

    @E("adiciono o produto selecionado ao carrinho")
    public void adicionoProdutoSelecionadoAoCarrinho() {
        CarrinhoRequest carrinhoRequest = new CarrinhoRequest();
        List<ItemCarrinho> itens = new ArrayList<>();
        
        ItemCarrinho item = new ItemCarrinho();
        item.setIdProduto(produtoSelecionado.getId());
        item.setQuantidade(1);
        itens.add(item);
        
        carrinhoRequest.setProdutos(itens);
        
        tempoInicio = System.currentTimeMillis();
        carrinhoService.cadastrarCarrinho(carrinhoRequest, token);
        temposOperacoes.put("criarCarrinho", System.currentTimeMillis() - tempoInicio);
    }

    @Então("o produto deve ser adicionado ao carrinho com sucesso")
    public void produtoDeveSerAdicionadoAoCarrinhoComSucesso() {
        Assert.assertEquals(201, carrinhoService.getStatusCode());
        Assert.assertEquals("Cadastro realizado com sucesso", carrinhoService.getResponseMessage().getMessage());
        
        // Buscar o carrinho para verificar se o produto foi adicionado corretamente
        tempoInicio = System.currentTimeMillis();
        carrinhoService.buscarCarrinhoPorId(carrinhoService.getResponseMessage().getId());
        temposOperacoes.put("buscarCarrinho", System.currentTimeMillis() - tempoInicio);
        
        carrinho = carrinhoService.getCarrinho();
        Assert.assertEquals(200, carrinhoService.getStatusCode());
        
        // Verificar se o produto está no carrinho
        boolean produtoEncontrado = false;
        for (ItemCarrinho item : carrinho.getProdutos()) {
            if (item.getIdProduto().equals(produtoSelecionado.getId())) {
                produtoEncontrado = true;
                break;
            }
        }
        Assert.assertTrue("O produto selecionado deve estar no carrinho", produtoEncontrado);
    }

    @Quando("concluo a compra")
    public void concluoACompra() {
        tempoInicio = System.currentTimeMillis();
        carrinhoService.concluirCompra(carrinho.getId(), token);
        temposOperacoes.put("concluirCompra", System.currentTimeMillis() - tempoInicio);
    }

    @Então("a compra deve ser finalizada com sucesso")
    public void compraDeveSerFinalizadaComSucesso() {
        Assert.assertEquals(200, carrinhoService.getStatusCode());
        Assert.assertEquals("Registro excluído com sucesso", carrinhoService.getResponseMessage().getMessage());
    }

    @E("o carrinho deve ser excluído")
    public void carrinhoDeveSerExcluido() {
        // Tentar buscar o carrinho que foi excluído
        carrinhoService.buscarCarrinhoPorId(carrinho.getId());
        Assert.assertEquals(400, carrinhoService.getStatusCode());
        Assert.assertEquals("Carrinho não encontrado", carrinhoService.getResponseMessage().getMessage());
    }

    @E("o estoque do produto deve ser atualizado")
    public void estoqueDeveSerAtualizado() {
        // Verificar se o estoque do produto foi atualizado
        produtoService.buscarProdutoPorId(produtoSelecionado.getId());
        Assert.assertEquals(200, produtoService.getStatusCode());
        
        Produto produtoAtualizado = produtoService.getProduto();
        Assert.assertEquals("O estoque deve ser decrementado pela quantidade comprada", 
                           quantidadeOriginal - 1, produtoAtualizado.getQuantidade());
    }
    
    // Método para validação de performance
    @Então("o tempo de resposta de todas as operações deve estar dentro do limite aceitável")
    public void tempoDeRespostaDeveEstarDentroDoLimite() {
        // Definir limites aceitáveis para cada operação (em milissegundos)
        Map<String, Long> limitesAceitaveis = new HashMap<>();
        limitesAceitaveis.put("cadastroUsuario", 2000L);
        limitesAceitaveis.put("login", 1000L);
        limitesAceitaveis.put("buscarProdutos", 1000L);
        limitesAceitaveis.put("criarCarrinho", 1500L);
        limitesAceitaveis.put("buscarCarrinho", 1000L);
        limitesAceitaveis.put("concluirCompra", 1500L);
        
        // Validar cada operação
        for (Map.Entry<String, Long> entry : temposOperacoes.entrySet()) {
            String operacao = entry.getKey();
            Long tempoReal = entry.getValue();
            Long limiteAceitavel = limitesAceitaveis.get(operacao);
            
            Assert.assertTrue(
                String.format("Tempo de resposta para operação '%s' (%d ms) excede o limite aceitável (%d ms)", 
                             operacao, tempoReal, limiteAceitavel),
                tempoReal <= limiteAceitavel
            );
        }
    }
}
```

## Exemplo de Validação de Consistência de Dados

Abaixo está um exemplo de como seria a implementação de uma classe para validação de consistência de dados entre produtos e carrinhos:

```java
package br.com.tim.api.validation.consistency;

import br.com.tim.api.models.*;
import br.com.tim.api.services.*;
import net.thucydides.core.annotations.Steps;
import org.junit.Assert;

public class ProdutoCarrinhoConsistencyValidator {

    @Steps
    private ProdutoService produtoService;

    @Steps
    private CarrinhoService carrinhoService;

    /**
     * Valida a consistência dos dados de um produto no carrinho
     * @param idProduto ID do produto
     * @param idCarrinho ID do carrinho
     * @return true se os dados estão consistentes, false caso contrário
     */
    public boolean validarConsistenciaProdutoCarrinho(String idProduto, String idCarrinho) {
        // Buscar produto
        produtoService.buscarProdutoPorId(idProduto);
        if (produtoService.getStatusCode() != 200) {
            return false;
        }
        Produto produto = produtoService.getProduto();
        
        // Buscar carrinho
        carrinhoService.buscarCarrinhoPorId(idCarrinho);
        if (carrinhoService.getStatusCode() != 200) {
            return false;
        }
        Carrinho carrinho = carrinhoService.getCarrinho();
        
        // Verificar se o produto está no carrinho
        ItemCarrinho itemCarrinho = null;
        for (ItemCarrinho item : carrinho.getProdutos()) {
            if (item.getIdProduto().equals(idProduto)) {
                itemCarrinho = item;
                break;
            }
        }
        
        if (itemCarrinho == null) {
            return false;
        }
        
        // Validar consistência dos dados
        boolean nomeConsistente = itemCarrinho.getNome().equals(produto.getNome());
        boolean precoConsistente = itemCarrinho.getPreco() == produto.getPreco();
        
        return nomeConsistente && precoConsistente;
    }
    
    /**
     * Valida se a alteração de um produto é refletida no carrinho
     * @param idProduto ID do produto
     * @param idCarrinho ID do carrinho
     * @param novoNome Novo nome do produto
     * @param novoPreco Novo preço do produto
     * @param token Token de autenticação do administrador
     * @return true se a alteração foi refletida corretamente, false caso contrário
     */
    public boolean validarReflexoAlteracaoProduto(String idProduto, String idCarrinho, 
                                                 String novoNome, int novoPreco, String token) {
        // Buscar produto original
        produtoService.buscarProdutoPorId(idProduto);
        if (produtoService.getStatusCode() != 200) {
            return false;
        }
        Produto produtoOriginal = produtoService.getProduto();
        
        // Alterar produto
        produtoOriginal.setNome(novoNome);
        produtoOriginal.setPreco(novoPreco);
        produtoService.atualizarProduto(produtoOriginal, token);
        
        if (produtoService.getStatusCode() != 200) {
            return false;
        }
        
        // Buscar carrinho após alteração
        carrinhoService.buscarCarrinhoPorId(idCarrinho);
        if (carrinhoService.getStatusCode() != 200) {
            return false;
        }
        Carrinho carrinho = carrinhoService.getCarrinho();
        
        // Verificar se o produto no carrinho foi atualizado
        ItemCarrinho itemCarrinho = null;
        for (ItemCarrinho item : carrinho.getProdutos()) {
            if (item.getIdProduto().equals(idProduto)) {
                itemCarrinho = item;
                break;
            }
        }
        
        if (itemCarrinho == null) {
            return false;
        }
        
        // Validar se os dados foram atualizados
        boolean nomeAtualizado = itemCarrinho.getNome().equals(novoNome);
        boolean precoAtualizado = itemCarrinho.getPreco() == novoPreco;
        
        return nomeAtualizado && precoAtualizado;
    }
}
```

## Exemplo de Validação de Segurança

Abaixo está um exemplo de como seria a implementação de uma classe para validação de segurança e autorização:

```java
package br.com.tim.api.validation.security;

import br.com.tim.api.models.*;
import br.com.tim.api.services.*;
import net.thucydides.core.annotations.Steps;
import org.junit.Assert;

import java.util.HashMap;
import java.util.Map;

public class SecurityValidator {

    @Steps
    private UsuarioService usuarioService;

    @Steps
    private LoginService loginService;

    @Steps
    private ProdutoService produtoService;

    @Steps
    private CarrinhoService carrinhoService;

    /**
     * Valida que um token expirado não permite acesso a recursos protegidos
     * @param token Token expirado ou inválido
     * @return true se o acesso foi negado, false se foi permitido
     */
    public boolean validarTokenExpirado(String token) {
        // Tentar acessar recursos protegidos com token inválido
        Map<String, Integer> resultados = new HashMap<>();
        
        // Tentar listar usuários (recurso protegido)
        usuarioService.buscarTodosUsuarios(token);
        resultados.put("listarUsuarios", usuarioService.getStatusCode());
        
        // Tentar cadastrar produto (recurso protegido)
        Produto produto = new Produto();
        produto.setNome("Produto Teste");
        produto.setPreco(100);
        produto.setDescricao("Descrição teste");
        produto.setQuantidade(10);
        
        produtoService.cadastrarProduto(produto, token);
        resultados.put("cadastrarProduto", produtoService.getStatusCode());
        
        // Verificar se todos os acessos foram negados (código 401)
        for (Map.Entry<String, Integer> entry : resultados.entrySet()) {
            if (entry.getValue() != 401) {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Valida que um usuário comum não pode realizar operações administrativas
     * @param emailUsuario Email do usuário comum
     * @param senhaUsuario Senha do usuário comum
     * @return true se as operações administrativas foram negadas, false caso contrário
     */
    public boolean validarPermissoesUsuarioComum(String emailUsuario, String senhaUsuario) {
        // Realizar login como usuário comum
        Login login = new Login();
        login.setEmail(emailUsuario);
        login.setPassword(senhaUsuario);
        
        loginService.realizarLogin(login);
        if (loginService.getStatusCode() != 200) {
            return false;
        }
        
        String token = loginService.getLoginResponse().getAuthorization();
        Map<String, Integer> resultados = new HashMap<>();
        
        // Tentar cadastrar produto (operação administrativa)
        Produto produto = new Produto();
        produto.setNome("Produto Teste " + System.currentTimeMillis());
        produto.setPreco(100);
        produto.setDescricao("Descrição teste");
        produto.setQuantidade(10);
        
        produtoService.cadastrarProduto(produto, token);
        resultados.put("cadastrarProduto", produtoService.getStatusCode());
        
        // Tentar excluir um produto existente (operação administrativa)
        produtoService.buscarTodosProdutos();
        if (produtoService.getStatusCode() == 200 && !produtoService.getProdutosResponse().getProdutos().isEmpty()) {
            String idProduto = produtoService.getProdutosResponse().getProdutos().get(0).getId();
            produtoService.excluirProduto(idProduto, token);
            resultados.put("excluirProduto", produtoService.getStatusCode());
        }
        
        // Verificar se todas as operações administrativas foram negadas (código 403)
        for (Map.Entry<String, Integer> entry : resultados.entrySet()) {
            if (entry.getValue() != 403) {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Valida que dados sensíveis não são expostos nas respostas da API
     * @return true se os dados sensíveis estão protegidos, false caso contrário
     */
    public boolean validarProtecaoDadosSensiveis() {
        // Listar todos os usuários
        usuarioService.buscarTodosUsuarios();
        if (usuarioService.getStatusCode() != 200) {
            return false;
        }
        
        // Verificar se as senhas não estão expostas
        for (Usuario usuario : usuarioService.getUsuariosResponse().getUsuarios()) {
            // A senha não deve estar presente na resposta
            if (usuario.getPassword() != null && !usuario.getPassword().isEmpty()) {
                return false;
            }
        }
        
        return true;
    }
}
```

## Exemplo de Validação de Performance

Abaixo está um exemplo de como seria a implementação de uma classe para validação de performance:

```java
package br.com.tim.api.validation.performance;

import br.com.tim.api.models.*;
import br.com.tim.api.services.*;
import net.thucydides.core.annotations.Steps;
import org.junit.Assert;

import java.util.HashMap;
import java.util.Map;

public class PerformanceValidator {

    @Steps
    private UsuarioService usuarioService;

    @Steps
    private LoginService loginService;

    @Steps
    private ProdutoService produtoService;

    @Steps
    private CarrinhoService carrinhoService;

    // Limites de tempo aceitáveis para cada operação (em milissegundos)
    private static final Map<String, Long> LIMITES_TEMPO = new HashMap<>();
    
    static {
        LIMITES_TEMPO.put("login", 1000L);
        LIMITES_TEMPO.put("listarUsuarios", 1500L);
        LIMITES_TEMPO.put("listarProdutos", 1500L);
        LIMITES_TEMPO.put("listarCarrinhos", 1500L);
        LIMITES_TEMPO.put("cadastrarUsuario", 2000L);
        LIMITES_TEMPO.put("cadastrarProduto", 2000L);
        LIMITES_TEMPO.put("cadastrarCarrinho", 2000L);
        LIMITES_TEMPO.put("buscarUsuario", 1000L);
        LIMITES_TEMPO.put("buscarProduto", 1000L);
        LIMITES_TEMPO.put("buscarCarrinho", 1000L);
        LIMITES_TEMPO.put("atualizarUsuario", 2000L);
        LIMITES_TEMPO.put("atualizarProduto", 2000L);
        LIMITES_TEMPO.put("excluirUsuario", 1500L);
        LIMITES_TEMPO.put("excluirProduto", 1500L);
        LIMITES_TEMPO.put("concluirCompra", 2000L);
        LIMITES_TEMPO.put("cancelarCompra", 1500L);
    }
    
    /**
     * Valida o tempo de resposta de uma operação
     * @param operacao Nome da operação
     * @param tempoExecucao Tempo de execução em milissegundos
     * @return true se o tempo está dentro do limite aceitável, false caso contrário
     */
    public boolean validarTempoResposta(String operacao, long tempoExecucao) {
        if (!LIMITES_TEMPO.containsKey(operacao)) {
            throw new IllegalArgumentException("Operação não reconhecida: " + operacao);
        }
        
        long limiteAceitavel = LIMITES_TEMPO.get(operacao);
        return tempoExecucao <= limiteAceitavel;
    }
    
    /**
     * Mede e valida o tempo de resposta para login
     * @param email Email do usuário
     * @param senha Senha do usuário
     * @return true se o tempo está dentro do limite aceitável, false caso contrário
     */
    public boolean medirEValidarTempoLogin(String email, String senha) {
        Login login = new Login();
        login.setEmail(email);
        login.setPassword(senha);
        
        long inicio = System.currentTimeMillis();
        loginService.realizarLogin(login);
        long tempoExecucao = System.currentTimeMillis() - inicio;
        
        return validarTempoResposta("login", tempoExecucao);
    }
    
    /**
     * Mede e valida o tempo de resposta para listar produtos
     * @return true se o tempo está dentro do limite aceitável, false caso contrário
     */
    public boolean medirEValidarTempoListarProdutos() {
        long inicio = System.currentTimeMillis();
        produtoService.buscarTodosProdutos();
        long tempoExecucao = System.currentTimeMillis() - inicio;
        
        return validarTempoResposta("listarProdutos", tempoExecucao);
    }
    
    /**
     * Mede e valida o tempo de resposta para o fluxo completo de compra
     * @param token Token de autenticação
     * @param idProduto ID do produto a ser comprado
     * @return true se todos os tempos estão dentro dos limites aceitáveis, false caso contrário
     */
    public boolean medirEValidarTempoFluxoCompra(String token, String idProduto) {
        Map<String, Long> temposOperacoes = new HashMap<>();
        boolean todosTemposValidos = true;
        
        // Buscar produto
        long inicio = System.currentTimeMillis();
        produtoService.buscarProdutoPorId(idProduto);
        temposOperacoes.put("buscarProduto", System.currentTimeMillis() - inicio);
        
        if (produtoService.getStatusCode() != 200) {
            return false;
        }
        
        // Criar carrinho
        CarrinhoRequest carrinhoRequest = new CarrinhoRequest();
        List<ItemCarrinho> itens = new ArrayList<>();
        
        ItemCarrinho item = new ItemCarrinho();
        item.setIdProduto(idProduto);
        item.setQuantidade(1);
        itens.add(item);
        
        carrinhoRequest.setProdutos(itens);
        
        inicio = System.currentTimeMillis();
        carrinhoService.cadastrarCarrinho(carrinhoRequest, token);
        temposOperacoes.put("cadastrarCarrinho", System.currentTimeMillis() - inicio);
        
        if (carrinhoService.getStatusCode() != 201) {
            return false;
        }
        
        String idCarrinho = carrinhoService.getResponseMessage().getId();
        
        // Buscar carrinho
        inicio = System.currentTimeMillis();
        carrinhoService.buscarCarrinhoPorId(idCarrinho);
        temposOperacoes.put("buscarCarrinho", System.currentTimeMillis() - inicio);
        
        if (carrinhoService.getStatusCode() != 200) {
            return false;
        }
        
        // Concluir compra
        inicio = System.currentTimeMillis();
        carrinhoService.concluirCompra(idCarrinho, token);
        temposOperacoes.put("concluirCompra", System.currentTimeMillis() - inicio);
        
        // Validar todos os tempos
        for (Map.Entry<String, Long> entry : temposOperacoes.entrySet()) {
            if (!validarTempoResposta(entry.getKey(), entry.getValue())) {
                todosTemposValidos = false;
                System.out.println("Tempo excedido para operação " + entry.getKey() + 
                                  ": " + entry.getValue() + "ms (limite: " + 
                                  LIMITES_TEMPO.get(entry.getKey()) + "ms)");
            }
        }
        
        return todosTemposValidos;
    }
}