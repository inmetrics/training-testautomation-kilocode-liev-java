package br.com.tim.api.azure.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para representar um anexo de teste no Azure Test Plans
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TestAttachmentDto {
    
    /**
     * Nome do arquivo anexado
     */
    private String fileName;
    
    /**
     * Tipo de conteúdo do anexo (MIME type)
     */
    private String contentType;
    
    /**
     * Descrição do anexo
     */
    private String description;
    
    /**
     * Conteúdo do anexo em formato Base64
     */
    private String base64Content;
    
    /**
     * Caminho do arquivo no sistema de arquivos
     */
    private String filePath;
    
    /**
     * Tipo de anexo (Screenshot, Log, etc.)
     */
    private AttachmentType attachmentType;
    
    /**
     * Enum para representar os tipos de anexo
     */
    public enum AttachmentType {
        SCREENSHOT("Screenshot"),
        LOG("Log"),
        REPORT("Report"),
        OTHER("Other");
        
        private final String value;
        
        AttachmentType(String value) {
            this.value = value;
        }
        
        public String getValue() {
            return value;
        }
    }
}