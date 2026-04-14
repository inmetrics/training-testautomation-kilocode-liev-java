package br.com.tim.api.azure.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para mapear casos de teste do Serenity para casos de teste do Azure
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TestCaseMappingDto {
    
    /**
     * ID do caso de teste no Azure Test Plans
     */
    private String azureTestCaseId;
    
    /**
     * ID do ponto de teste no Azure Test Plans
     */
    private String azureTestPointId;
    
    /**
     * Nome do teste no Serenity
     */
    private String serenityTestName;
    
    /**
     * ID do cenário no Serenity
     */
    private String serenityScenarioId;
    
    /**
     * Nome da feature no Serenity
     */
    private String serenityFeatureName;
    
    /**
     * Tags associadas ao teste no Serenity
     */
    private String[] serenityTags;
}