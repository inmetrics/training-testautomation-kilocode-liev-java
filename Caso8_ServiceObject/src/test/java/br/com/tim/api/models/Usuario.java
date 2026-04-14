package br.com.tim.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Modelo de dados para representar um usuário
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Usuario {
    
    private String _id;
    private String nome;
    private String email;
    private String password;
    private String administrador;
    
    /**
     * Cria um usuário comum para testes
     * @param nome Nome do usuário
     * @param email Email do usuário
     * @param password Senha do usuário
     * @return Instância de usuário
     */
    public static Usuario criarUsuarioTeste(String nome, String email, String password) {
        return Usuario.builder()
                .nome(nome)
                .email(email)
                .password(password)
                .administrador("false")
                .build();
    }
    
    /**
     * Cria um usuário administrador para testes
     * @param nome Nome do administrador
     * @param email Email do administrador
     * @param password Senha do administrador
     * @return Instância de usuário administrador
     */
    public static Usuario criarAdminTeste(String nome, String email, String password) {
        return Usuario.builder()
                .nome(nome)
                .email(email)
                .password(password)
                .administrador("true")
                .build();
    }
}