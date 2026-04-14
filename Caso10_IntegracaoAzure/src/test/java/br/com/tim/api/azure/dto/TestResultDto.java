package br.com.tim.api.azure.dto;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para representar o resultado de um teste no Azure Test Plans
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TestResultDto {
    
    /**
     * ID do caso de teste no Azure Test Plans
     */
    private String testCaseId;
    
    /**
     * ID do ponto de teste no Azure Test Plans
     */
    private String testPointId;
    
    /**
     * Nome do teste
     */
    private String testName;
    
    /**
     * Status do resultado do teste (Passed, Failed, etc.)
     */
    private String outcome;
    
    /**
     * Data e hora de início do teste
     */
    private String startedDate;
    
    /**
     * Data e hora de conclusão do teste
     */
    private String completedDate;
    
    /**
     * Duração do teste em milissegundos
     */
    private long durationInMs;
    
    /**
     * Mensagem de erro (se houver)
     */
    private String errorMessage;
    
    /**
     * Stack trace do erro (se houver)
     */
    private String stackTrace;
    
    /**
     * Lista de anexos (screenshots, logs, etc.)
     */
    private List<TestAttachmentDto> attachments;
    
    /**
     * Comentário ou observação sobre o teste
     */
    private String comment;
    
    /**
     * Inicializa a lista de anexos
     */
    public void initializeAttachments() {
        if (attachments == null) {
            attachments = new ArrayList<>();
        }
    }
    
    /**
     * Adiciona um anexo ao resultado do teste
     * @param attachment Anexo a ser adicionado
     */
    public void addAttachment(TestAttachmentDto attachment) {
        initializeAttachments();
        attachments.add(attachment);
    }
    
    /**
     * Define a data e hora de início do teste
     * @param dateTime Data e hora de início
     */
    public void setStartedDateTime(LocalDateTime dateTime) {
        this.startedDate = dateTime.format(DateTimeFormatter.ISO_DATE_TIME);
    }
    
    /**
     * Define a data e hora de conclusão do teste
     * @param dateTime Data e hora de conclusão
     */
    public void setCompletedDateTime(LocalDateTime dateTime) {
        this.completedDate = dateTime.format(DateTimeFormatter.ISO_DATE_TIME);
    }
}