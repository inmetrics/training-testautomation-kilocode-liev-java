package br.com.tim.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Modelo de dados para representar uma requisição de carrinho
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CarrinhoRequest {
    
    private List<ItemCarrinho> produtos;
    
    /**
     * Cria uma requisição de carrinho para testes
     * @param produtos Lista de produtos para o carrinho
     * @return Instância de requisição de carrinho
     */
    public static CarrinhoRequest criarCarrinhoRequestTeste(List<ItemCarrinho> produtos) {
        return CarrinhoRequest.builder()
                .produtos(produtos)
                .build();
    }
}