package br.com.tim.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Modelo de dados para representar um item do carrinho
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ItemCarrinho {
    
    private String idProduto;
    private Integer quantidade;
    private Integer precoUnitario;
    
    /**
     * Cria um item de carrinho para testes
     * @param idProduto ID do produto
     * @param quantidade Quantidade do produto
     * @return Instância de item de carrinho
     */
    public static ItemCarrinho criarItemCarrinhoTeste(String idProduto, Integer quantidade) {
        return ItemCarrinho.builder()
                .idProduto(idProduto)
                .quantidade(quantidade)
                .build();
    }
}