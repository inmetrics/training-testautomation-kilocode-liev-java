package br.com.tim.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Modelo de dados para representar credenciais de login
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Login {
    
    private String email;
    private String password;
    
    /**
     * Cria credenciais de login para testes
     * @param email Email do usuário
     * @param password Senha do usuário
     * @return Instância de credenciais de login
     */
    public static Login criarLoginTeste(String email, String password) {
        return Login.builder()
                .email(email)
                .password(password)
                .build();
    }
}