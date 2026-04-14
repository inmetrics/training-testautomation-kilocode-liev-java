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
 * DTO para representar uma execução de testes no Azure Test Plans
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TestRunDto {
    
    /**
     * ID da execução de testes
     */
    private String id;
    
    /**
     * Nome da execução de testes
     */
    private String name;
    
    /**
     * Plano de teste associado
     */
    private String testPlanId;
    
    /**
     * Data e hora de início da execução
     */
    private String startedDate;
    
    /**
     * Data e hora de conclusão da execução
     */
    private String completedDate;
    
    /**
     * Estado da execução (InProgress, Completed, etc.)
     */
    private String state;
    
    /**
     * Lista de resultados de testes
     */
    private List<TestResultDto> results;
    
    /**
     * Inicializa a lista de resultados
     */
    public void initializeResults() {
        if (results == null) {
            results = new ArrayList<>();
        }
    }
    
    /**
     * Adiciona um resultado de teste à execução
     * @param result Resultado a ser adicionado
     */
    public void addResult(TestResultDto result) {
        initializeResults();
        results.add(result);
    }
    
    /**
     * Define a data e hora de início da execução
     * @param dateTime Data e hora de início
     */
    public void setStartedDateTime(LocalDateTime dateTime) {
        this.startedDate = dateTime.format(DateTimeFormatter.ISO_DATE_TIME);
    }
    
    /**
     * Define a data e hora de conclusão da execução
     * @param dateTime Data e hora de conclusão
     */
    public void setCompletedDateTime(LocalDateTime dateTime) {
        this.completedDate = dateTime.format(DateTimeFormatter.ISO_DATE_TIME);
    }
}