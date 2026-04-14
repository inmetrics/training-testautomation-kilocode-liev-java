package br.com.tim.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Modelo de dados para representar um produto
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Produto {
    
    private String _id;
    private String nome;
    private Integer preco;
    private String descricao;
    private Integer quantidade;
    
    /**
     * Cria um produto para testes
     * @param nome Nome do produto
     * @param preco Preço do produto
     * @param descricao Descrição do produto
     * @param quantidade Quantidade em estoque
     * @return Instância de produto
     */
    public static Produto criarProdutoTeste(String nome, Integer preco, String descricao, Integer quantidade) {
        return Produto.builder()
                .nome(nome)
                .preco(preco)
                .descricao(descricao)
                .quantidade(quantidade)
                .build();
    }
}