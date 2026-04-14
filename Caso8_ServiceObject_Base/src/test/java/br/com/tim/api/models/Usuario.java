package test.java.br.com.tim.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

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
    
    private Long id;
    private String nome;
    private String email;
    private String senha;
    private String telefone;
    private String cpf;
    private Boolean ativo;
    private String perfil;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
    
    /**
     * Cria um usuário com dados básicos para testes
     * @param nome Nome do usuário
     * @param email Email do usuário
     * @param senha Senha do usuário
     * @return Instância de usuário
     */
    public static Usuario criarUsuarioTeste(String nome, String email, String senha) {
        return Usuario.builder()
                .nome(nome)
                .email(email)
                .senha(senha)
                .ativo(true)
                .perfil("USUARIO")
                .build();
    }
    
    /**
     * Cria um usuário administrador para testes
     * @param nome Nome do administrador
     * @param email Email do administrador
     * @param senha Senha do administrador
     * @return Instância de usuário administrador
     */
    public static Usuario criarAdminTeste(String nome, String email, String senha) {
        return Usuario.builder()
                .nome(nome)
                .email(email)
                .senha(senha)
                .ativo(true)
                .perfil("ADMIN")
                .build();
    }
}