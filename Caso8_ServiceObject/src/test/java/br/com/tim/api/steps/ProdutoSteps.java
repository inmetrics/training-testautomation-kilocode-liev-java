package br.com.tim.api.steps;

import br.com.tim.api.models.Produto;
import br.com.tim.api.models.CarrinhoRequest;
import br.com.tim.api.models.ItemCarrinho;
import br.com.tim.api.services.ProdutoService;
import br.com.tim.api.services.LoginService;
import br.com.tim.api.services.CarrinhoService;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;
import io.cucumber.java.pt.Então;
import io.restassured.response.Response;
import net.thucydides.core.annotations.Steps;
import org.junit.Assert;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Classe de steps para os cenários de teste de produtos
 */
public class ProdutoSteps {

    @Steps
    private ProdutoService produtoService;
    
    @Steps
    private LoginService loginService;
    
    @Steps
    private LoginSteps loginSteps;
    
    private Produto produto;
    private Response response;
    private String produtoId;
    private List<Produto> listaProdutos;
    
    @Dado("que estou autenticado como administrador")
    public void queEstouAutenticadoComoAdministrador() {
        // Obter token de administrador válido usando a nova lógica
        String token = loginSteps.obterTokenAdminValido();
        
        // Configurar o token para o serviço (agora com tratamento para token nulo)
        produtoService.setAuthToken(token);
        
        // Verificar se o token foi obtido com sucesso
        Assert.assertNotNull("Não foi possível obter um token de administrador válido", token);
        Assert.assertFalse("Token de administrador está vazio", token.isEmpty());
    }
    
    @Dado("que estou autenticado como usuário comum")
    public void queEstouAutenticadoComoUsuarioComum() {
        // Obter token de usuário comum válido usando a nova lógica
        String token = loginSteps.obterTokenValido();
        
        // Configurar o token para o serviço (agora com tratamento para token nulo)
        produtoService.setAuthToken(token);
        
        // Verificar se o token foi obtido com sucesso
        Assert.assertNotNull("Não foi possível obter um token de usuário válido", token);
        Assert.assertFalse("Token de usuário está vazio", token.isEmpty());
    }
    
    @Dado("que existe um produto cadastrado")
    public void queExisteUmProdutoCadastrado() {
        // Primeiro, vamos buscar todos os produtos
        response = produtoService.buscarTodosProdutos();
        listaProdutos = produtoService.extrairListaDeProdutos();
        
        // Se existir pelo menos um produto, usamos o primeiro
        if (listaProdutos != null && !listaProdutos.isEmpty()) {
            produto = listaProdutos.get(0);
            produtoId = produto.get_id();
        } else {
            // Se não existir nenhum produto, criamos um novo (requer autenticação como admin)
            String token = loginSteps.obterTokenAdminValido();
            produtoService.setAuthToken(token);
            
            produto = Produto.criarProdutoTeste("Produto Teste", 100, "Produto para teste", 10);
            response = produtoService.criarProduto(produto);
            produtoId = produtoService.extrairIdProdutoCriado();
        }
    }
    
    @Dado("que existe um produto cadastrado com nome {string}")
    public void queExisteUmProdutoCadastradoComNome(String nome) {
        // Primeiro, verificamos se já existe um produto com esse nome
        Map<String, Object> filtros = new HashMap<>();
        filtros.put("nome", nome);
        response = produtoService.buscarProdutosComFiltro(filtros);
        listaProdutos = produtoService.extrairListaDeProdutos();
        
        // Se existir, usamos ele
        if (listaProdutos != null && !listaProdutos.isEmpty()) {
            produto = listaProdutos.get(0);
            produtoId = produto.get_id();
        } else {
            // Se não existir, criamos um novo (requer autenticação como admin)
            String token = loginSteps.obterTokenAdminValido();
            produtoService.setAuthToken(token);
            
            produto = Produto.criarProdutoTeste(nome, 100, "Produto para teste", 10);
            response = produtoService.criarProduto(produto);
            produtoId = produtoService.extrairIdProdutoCriado();
        }
    }
    
    @Dado("que existe um produto cadastrado sem estar em carrinhos")
    public void queExisteUmProdutoCadastradoSemEstarEmCarrinhos() {
        // Implementação simplificada - na prática, precisaríamos verificar quais produtos não estão em carrinhos
        String token = loginSteps.obterTokenAdminValido();
        produtoService.setAuthToken(token);
        
        produto = Produto.criarProdutoTeste("Produto Sem Carrinho", 100, "Produto para teste sem carrinho", 10);
        response = produtoService.criarProduto(produto);
        produtoId = produtoService.extrairIdProdutoCriado();
    }
    
    @Dado("que existe um produto cadastrado que está em um carrinho")
    public void queExisteUmProdutoCadastradoQueEstaEmUmCarrinho() {
        // Primeiro criamos um produto
        String token = loginSteps.obterTokenAdminValido();
        produtoService.setAuthToken(token);
        
        produto = Produto.criarProdutoTeste("Produto Com Carrinho " + System.currentTimeMillis(), 100, "Produto para teste com carrinho", 10);
        response = produtoService.criarProduto(produto);
        produtoId = produtoService.extrairIdProdutoCriado();
        
        // Agora vamos adicionar este produto a um carrinho
        try {
            // Importamos o CarrinhoService e criamos uma instância
            CarrinhoService carrinhoService = new CarrinhoService();
            carrinhoService.setAuthToken(token);
            
            // Criamos um objeto CarrinhoRequest com o produto
            CarrinhoRequest carrinhoRequest = new CarrinhoRequest();
            List<ItemCarrinho> produtos = new ArrayList<>();
            
            // Adicionamos o produto ao carrinho
            ItemCarrinho item = new ItemCarrinho();
            item.setIdProduto(produtoId);
            item.setQuantidade(1);
            produtos.add(item);
            
            carrinhoRequest.setProdutos(produtos);
            
            // Criamos o carrinho
            Response carrinhoResponse = carrinhoService.criarCarrinho(carrinhoRequest);
            
            // Verificamos se o carrinho foi criado com sucesso
            if (carrinhoResponse.statusCode() != 201) {
                throw new RuntimeException("Não foi possível criar o carrinho: " + carrinhoResponse.asString());
            }
        } catch (Exception e) {
            // Em caso de erro, ainda usamos o produto criado, mas o teste pode falhar
            System.out.println("Erro ao adicionar produto ao carrinho: " + e.getMessage());
        }
    }
    
    @Dado("que existe um produto com quantidade insuficiente em estoque")
    public void queExisteUmProdutoComQuantidadeInsuficienteEmEstoque() {
        String token = loginSteps.obterTokenAdminValido();
        produtoService.setAuthToken(token);
        
        produto = Produto.criarProdutoTeste("Produto Estoque Baixo", 100, "Produto com estoque baixo", 1);
        response = produtoService.criarProduto(produto);
        produtoId = produtoService.extrairIdProdutoCriado();
    }
    
    @Dado("que possuo dados para cadastro de um novo produto")
    public void quePossuoDadosParaCadastroDeUmNovoProduto(DataTable dataTable) {
        List<Map<String, String>> dados = dataTable.asMaps(String.class, String.class);
        Map<String, String> linha = dados.get(0);
        
        String nome = linha.get("nome");
        // Adicionar timestamp ao nome do produto para garantir que seja único
        if (nome.contains("Único")) {
            nome = nome.replace("timestamp", String.valueOf(System.currentTimeMillis()));
        }
        
        Integer preco = Integer.parseInt(linha.get("preco"));
        String descricao = linha.get("descricao");
        Integer quantidade = Integer.parseInt(linha.get("quantidade"));
        
        produto = Produto.builder()
                .nome(nome)
                .preco(preco)
                .descricao(descricao)
                .quantidade(quantidade)
                .build();
    }
    
    @Dado("que possuo dados para atualização do produto")
    public void quePossuoDadosParaAtualizacaoDoProduto(DataTable dataTable) {
        List<Map<String, String>> dados = dataTable.asMaps(String.class, String.class);
        Map<String, String> linha = dados.get(0);
        
        String nome = linha.get("nome");
        // Adicionar timestamp ao nome do produto para garantir que seja único
        if (nome.contains("Único")) {
            nome = nome.replace("timestamp", String.valueOf(System.currentTimeMillis()));
        }
        
        Integer preco = Integer.parseInt(linha.get("preco"));
        String descricao = linha.get("descricao");
        Integer quantidade = Integer.parseInt(linha.get("quantidade"));
        
        produto = Produto.builder()
                .nome(nome)
                .preco(preco)
                .descricao(descricao)
                .quantidade(quantidade)
                .build();
    }
    
    @Quando("busco todos os produtos")
    public void buscoTodosOsProdutos() {
        response = produtoService.buscarTodosProdutos();
        listaProdutos = produtoService.extrairListaDeProdutos();
    }
    
    @Quando("busco o produto pelo ID")
    public void buscoOProdutoPeloId() {
        response = produtoService.buscarProdutoPorId(produtoId);
    }
    
    @Quando("busco o produto com ID {string}")
    public void buscoOProdutoComId(String id) {
        // Se o ID for "ID_INEXISTENTE", usamos um ID válido mas que não existe
        if (id.equals("ID_INEXISTENTE")) {
            id = "aaaaaaaaaaaaaaaa"; // ID com 16 caracteres alfanuméricos que provavelmente não existe
        }
        response = produtoService.buscarProdutoPorId(id);
    }
    
    @Quando("cadastro o produto")
    public void cadastroOProduto() {
        response = produtoService.criarProduto(produto);
        if (response.statusCode() == 201) {
            produtoId = produtoService.extrairIdProdutoCriado();
        }
    }
    
    @Quando("atualizo o produto")
    public void atualizoOProduto() {
        response = produtoService.atualizarProduto(produtoId, produto);
    }
    
    @Quando("atualizo o produto com ID {string}")
    public void atualizoOProdutoComId(String id) {
        // Se o ID for "ID_INEXISTENTE", geramos um ID aleatório que não existe
        if (id.equals("ID_INEXISTENTE")) {
            // Gerar um ID aleatório de 16 caracteres alfanuméricos que provavelmente não existe
            id = "inexist" + System.currentTimeMillis() % 1000000000;
            // Garantir que o ID tenha exatamente 16 caracteres
            while (id.length() < 16) {
                id += "0";
            }
            if (id.length() > 16) {
                id = id.substring(0, 16);
            }
        }
        response = produtoService.atualizarProduto(id, produto);
        if (response.statusCode() == 201) {
            produtoId = produtoService.extrairIdProdutoCriado();
        }
    }
    
    @Quando("excluo o produto")
    public void excluoOProduto() {
        response = produtoService.excluirProduto(produtoId);
    }
    
    @Então("a resposta de produto deve conter uma lista de produtos")
    public void aRespostaDeProdutoDeveConterUmaListaDeProdutos() {
        Assert.assertNotNull("Lista de produtos não encontrada", listaProdutos);
        Assert.assertFalse("Lista de produtos vazia", listaProdutos.isEmpty());
    }
    
    @Então("a resposta de produto deve conter os dados do produto")
    public void aRespostaDeProdutoDeveConterOsDadosDoProduto() {
        Produto produtoResposta = produtoService.extrairProduto();
        Assert.assertNotNull("Produto não encontrado", produtoResposta);
        Assert.assertEquals("ID do produto incorreto", produtoId, produtoResposta.get_id());
    }
    
    @Então("a resposta de produto deve conter o ID do produto criado")
    public void aRespostaDeProdutoDeveConterOIdDoProdutoCriado() {
        String id = produtoService.extrairIdProdutoCriado();
        Assert.assertNotNull("ID do produto não encontrado", id);
        Assert.assertFalse("ID do produto vazio", id.isEmpty());
    }
    
    @Então("o código de status da resposta de produto deve ser {int}")
    public void oCodigoDeStatusDaRespostaDeProdutoDeveSer(int statusCode) {
        Assert.assertEquals("Código de status incorreto", statusCode, response.statusCode());
    }
    
    @Então("a resposta de produto deve conter a mensagem {string}")
    public void aRespostaDeProdutoDeveConterAMensagem(String mensagem) {
        String mensagemResposta;
        try {
            mensagemResposta = produtoService.extrairMensagem();
        } catch (Exception e) {
            // Se não conseguir extrair a mensagem, verificamos se a resposta contém a mensagem esperada
            String responseBody = response.getBody().asString();
            if (responseBody.contains(mensagem)) {
                return; // Se contém a mensagem, o teste passa
            }
            mensagemResposta = null; // Caso contrário, definimos como null para falhar o teste
        }
        Assert.assertEquals("Mensagem incorreta", mensagem, mensagemResposta);
    }
}