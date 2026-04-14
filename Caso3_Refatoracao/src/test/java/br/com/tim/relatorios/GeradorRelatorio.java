package br.com.tim.relatorios;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

/**
 * Classe responsável por gerar relatórios de testes
 */
public class GeradorRelatorio {
    
    private static final String DIRETORIO_RELATORIOS = "target/relatorios/";
    
    /**
     * Gera um relatório de testes em formato CSV
     * @param nomeTeste Nome do teste
     * @param dados Dados do teste
     * @return Caminho do arquivo gerado
     */
    public String gerarRelatorioCSV(String nomeTeste, List<Map<String, Object>> dados) {
        try {
            // Cria o diretório se não existir
            File diretorio = new File(DIRETORIO_RELATORIOS);
            if (!diretorio.exists()) {
                diretorio.mkdirs();
            }
            
            // Define o nome do arquivo
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String nomeArquivo = DIRETORIO_RELATORIOS + nomeTeste + "_" + timestamp + ".csv";
            
            // Cria o arquivo
            FileWriter writer = new FileWriter(nomeArquivo);
            
            // Escreve o cabeçalho
            if (!dados.isEmpty()) {
                Map<String, Object> primeiraLinha = dados.get(0);
                boolean primeiro = true;
                for (String coluna : primeiraLinha.keySet()) {
                    if (!primeiro) {
                        writer.append(",");
                    }
                    writer.append(coluna);
                    primeiro = false;
                }
                writer.append("\n");
            }
            
            // Escreve os dados
            for (Map<String, Object> linha : dados) {
                boolean primeiro = true;
                for (Object valor : linha.values()) {
                    if (!primeiro) {
                        writer.append(",");
                    }
                    
                    // Formata o valor se for numérico
                    if (valor instanceof Double || valor instanceof Float) {
                        writer.append(formatarValorNumerico((Number) valor));
                    } else {
                        writer.append(valor != null ? valor.toString() : "");
                    }
                    
                    primeiro = false;
                }
                writer.append("\n");
            }
            
            writer.flush();
            writer.close();
            
            return nomeArquivo;
        } catch (IOException e) {
            throw new RuntimeException("Erro ao gerar relatório CSV", e);
        }
    }
    
    /**
     * Formata um valor numérico para exibição em relatórios
     * Este método tem funcionalidade semelhante ao formatarValorMonetario da BasePage
     * @param valor Valor a ser formatado
     * @return String formatada com o valor numérico
     */
    private String formatarValorNumerico(Number valor) {
        if (valor instanceof Double || valor instanceof Float) {
            return String.format("%.2f", valor).replace(".", ",");
        } else {
            return valor.toString();
        }
    }
    
    /**
     * Formata um valor monetário para exibição em relatórios
     * @param valor Valor a ser formatado
     * @return String formatada com o valor monetário
     */
    public String formatarValorMonetario(double valor) {
        return String.format("R$ %.2f", valor).replace(".", ",");
    }
    
    /**
     * Formata um percentual para exibição em relatórios
     * @param valor Valor a ser formatado
     * @return String formatada com o percentual
     */
    public String formatarPercentual(double valor) {
        return String.format("%.2f%%", valor).replace(".", ",");
    }
}