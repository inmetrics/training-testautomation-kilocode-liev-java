package br.com.tim.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Modelo de dados para representar um carrinho
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Carrinho {
    
    private String _id;
    private List<ItemCarrinho> produtos;
    private Integer precoTotal;
    private Integer quantidadeTotal;
    private String idUsuario;
    
    /**
     * Cria um carrinho para testes
     * @param produtos Lista de produtos no carrinho
     * @return Instância de carrinho
     */
    public static Carrinho criarCarrinhoTeste(List<ItemCarrinho> produtos) {
        return Carrinho.builder()
                .produtos(produtos)
                .build();
    }
}