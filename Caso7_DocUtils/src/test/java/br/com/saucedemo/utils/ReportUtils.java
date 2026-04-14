package test.java.br.com.saucedemo.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/**
 * Classe utilitária para geração de relatórios e capturas de tela
 */
public class ReportUtils {

    private static final String DEFAULT_SCREENSHOT_DIR = "target/screenshots";
    private static final String DEFAULT_REPORT_DIR = "target/custom-reports";

    /**
     * Captura uma screenshot e salva em um arquivo
     * 
     * @param driver    WebDriver
     * @param fileName  Nome do arquivo (sem extensão)
     * @param directory Diretório onde salvar a screenshot
     * @return Caminho do arquivo salvo
     * @throws IOException Se ocorrer um erro ao salvar o arquivo
     */
    public static String takeScreenshot(WebDriver driver, String fileName, String directory) throws IOException {
        // Verifica se o diretório existe, se não, cria
        File dir = new File(directory);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        
        // Adiciona timestamp ao nome do arquivo para evitar sobrescrita
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fullFileName = fileName + "_" + timestamp + ".png";
        String filePath = directory + File.separator + fullFileName;
        
        // Captura a screenshot
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        
        // Copia o arquivo para o destino
        Files.copy(screenshot.toPath(), Paths.get(filePath));
        
        return filePath;
    }

    /**
     * Captura uma screenshot e salva no diretório padrão
     * 
     * @param driver   WebDriver
     * @param fileName Nome do arquivo (sem extensão)
     * @return Caminho do arquivo salvo
     * @throws IOException Se ocorrer um erro ao salvar o arquivo
     */
    public static String takeScreenshot(WebDriver driver, String fileName) throws IOException {
        return takeScreenshot(driver, fileName, DEFAULT_SCREENSHOT_DIR);
    }

    /**
     * Captura uma screenshot em caso de falha de teste
     * 
     * @param driver    WebDriver
     * @param testName  Nome do teste
     * @param directory Diretório onde salvar a screenshot
     * @return Caminho do arquivo salvo
     * @throws IOException Se ocorrer um erro ao salvar o arquivo
     */
    public static String takeFailureScreenshot(WebDriver driver, String testName, String directory) throws IOException {
        return takeScreenshot(driver, "FAILURE_" + testName, directory);
    }

    /**
     * Captura uma screenshot em caso de falha de teste no diretório padrão
     * 
     * @param driver   WebDriver
     * @param testName Nome do teste
     * @return Caminho do arquivo salvo
     * @throws IOException Se ocorrer um erro ao salvar o arquivo
     */
    public static String takeFailureScreenshot(WebDriver driver, String testName) throws IOException {
        return takeFailureScreenshot(driver, testName, DEFAULT_SCREENSHOT_DIR);
    }

    /**
     * Gera um relatório HTML simples
     * 
     * @param title       Título do relatório
     * @param content     Conteúdo do relatório
     * @param fileName    Nome do arquivo (sem extensão)
     * @param directory   Diretório onde salvar o relatório
     * @param screenshots Lista de caminhos para screenshots a serem incluídas
     * @return Caminho do arquivo salvo
     * @throws IOException Se ocorrer um erro ao salvar o arquivo
     */
    public static String generateHtmlReport(String title, String content, String fileName, 
                                           String directory, List<String> screenshots) throws IOException {
        // Verifica se o diretório existe, se não, cria
        File dir = new File(directory);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        
        // Adiciona timestamp ao nome do arquivo para evitar sobrescrita
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fullFileName = fileName + "_" + timestamp + ".html";
        String filePath = directory + File.separator + fullFileName;
        
        // Constrói o HTML
        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>\n")
            .append("<html lang=\"pt-BR\">\n")
            .append("<head>\n")
            .append("    <meta charset=\"UTF-8\">\n")
            .append("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n")
            .append("    <title>").append(title).append("</title>\n")
            .append("    <style>\n")
            .append("        body { font-family: Arial, sans-serif; margin: 20px; }\n")
            .append("        h1 { color: #333; }\n")
            .append("        .timestamp { color: #666; font-size: 0.8em; }\n")
            .append("        .content { margin: 20px 0; }\n")
            .append("        .screenshots { margin: 20px 0; }\n")
            .append("        .screenshot { margin: 10px 0; }\n")
            .append("        img { max-width: 100%; border: 1px solid #ddd; }\n")
            .append("    </style>\n")
            .append("</head>\n")
            .append("<body>\n")
            .append("    <h1>").append(title).append("</h1>\n")
            .append("    <div class=\"timestamp\">Gerado em: ")
            .append(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date()))
            .append("</div>\n")
            .append("    <div class=\"content\">\n")
            .append(content.replace("\n", "<br>\n"))
            .append("    </div>\n");
        
        // Adiciona screenshots se houver
        if (screenshots != null && !screenshots.isEmpty()) {
            html.append("    <div class=\"screenshots\">\n")
                .append("        <h2>Screenshots</h2>\n");
            
            for (String screenshot : screenshots) {
                File screenshotFile = new File(screenshot);
                if (screenshotFile.exists()) {
                    String relativePath = getRelativePath(filePath, screenshot);
                    html.append("        <div class=\"screenshot\">\n")
                        .append("            <p>").append(screenshotFile.getName()).append("</p>\n")
                        .append("            <img src=\"").append(relativePath).append("\" alt=\"")
                        .append(screenshotFile.getName()).append("\">\n")
                        .append("        </div>\n");
                }
            }
            
            html.append("    </div>\n");
        }
        
        html.append("</body>\n")
            .append("</html>");
        
        // Salva o arquivo
        Files.write(Paths.get(filePath), html.toString().getBytes());
        
        return filePath;
    }

    /**
     * Gera um relatório HTML simples no diretório padrão
     * 
     * @param title       Título do relatório
     * @param content     Conteúdo do relatório
     * @param fileName    Nome do arquivo (sem extensão)
     * @param screenshots Lista de caminhos para screenshots a serem incluídas
     * @return Caminho do arquivo salvo
     * @throws IOException Se ocorrer um erro ao salvar o arquivo
     */
    public static String generateHtmlReport(String title, String content, String fileName, 
                                           List<String> screenshots) throws IOException {
        return generateHtmlReport(title, content, fileName, DEFAULT_REPORT_DIR, screenshots);
    }

    /**
     * Gera um relatório de teste em formato HTML
     * 
     * @param testName    Nome do teste
     * @param status      Status do teste (ex: "PASSED", "FAILED")
     * @param description Descrição do teste
     * @param steps       Lista de passos do teste com seus resultados
     * @param screenshots Lista de caminhos para screenshots
     * @return Caminho do arquivo salvo
     * @throws IOException Se ocorrer um erro ao salvar o arquivo
     */
    public static String generateTestReport(String testName, String status, String description,
                                           List<Map<String, String>> steps, List<String> screenshots) throws IOException {
        StringBuilder content = new StringBuilder();
        
        content.append("<h2>Informações do Teste</h2>\n")
               .append("<p><strong>Nome:</strong> ").append(testName).append("</p>\n")
               .append("<p><strong>Status:</strong> <span style=\"color: ")
               .append("PASSED".equalsIgnoreCase(status) ? "green" : "red").append(";\">")
               .append(status).append("</span></p>\n")
               .append("<p><strong>Descrição:</strong> ").append(description).append("</p>\n");
        
        if (steps != null && !steps.isEmpty()) {
            content.append("<h2>Passos do Teste</h2>\n")
                   .append("<table border=\"1\" cellpadding=\"5\" style=\"border-collapse: collapse; width: 100%;\">\n")
                   .append("<tr><th>Passo</th><th>Descrição</th><th>Resultado</th></tr>\n");
            
            for (Map<String, String> step : steps) {
                content.append("<tr>")
                       .append("<td>").append(step.getOrDefault("step", "")).append("</td>")
                       .append("<td>").append(step.getOrDefault("description", "")).append("</td>")
                       .append("<td style=\"color: ")
                       .append("PASSED".equalsIgnoreCase(step.getOrDefault("result", "")) ? "green" : "red")
                       .append(";\">").append(step.getOrDefault("result", "")).append("</td>")
                       .append("</tr>\n");
            }
            
            content.append("</table>\n");
        }
        
        return generateHtmlReport("Relatório de Teste: " + testName, content.toString(), 
                                 "test_report_" + testName.replaceAll("\\s+", "_"), 
                                 DEFAULT_REPORT_DIR, screenshots);
    }

    /**
     * Obtém o caminho relativo entre dois arquivos
     * 
     * @param from Caminho do arquivo de origem
     * @param to   Caminho do arquivo de destino
     * @return Caminho relativo
     */
    private static String getRelativePath(String from, String to) {
        Path pathFrom = Paths.get(from).getParent();
        Path pathTo = Paths.get(to);
        
        try {
            return pathFrom.relativize(pathTo).toString().replace('\\', '/');
        } catch (Exception e) {
            // Em caso de erro, retorna o caminho absoluto
            return to;
        }
    }

    /**
     * Limpa diretórios de relatórios e screenshots antigos
     * 
     * @param directory Diretório a ser limpo
     * @param daysOld   Idade mínima dos arquivos a serem removidos (em dias)
     * @return Número de arquivos removidos
     */
    public static int cleanupOldReports(String directory, int daysOld) {
        File dir = new File(directory);
        if (!dir.exists() || !dir.isDirectory()) {
            return 0;
        }
        
        long cutoffTime = System.currentTimeMillis() - (daysOld * 24L * 60L * 60L * 1000L);
        int count = 0;
        
        File[] files = dir.listFiles();
        if (files != null) {
            for (File file : files) {
                if (file.isFile() && file.lastModified() < cutoffTime) {
                    if (file.delete()) {
                        count++;
                    }
                }
            }
        }
        
        return count;
    }

    /**
     * Limpa diretórios de relatórios e screenshots antigos nos diretórios padrão
     * 
     * @param daysOld Idade mínima dos arquivos a serem removidos (em dias)
     * @return Número total de arquivos removidos
     */
    public static int cleanupOldReports(int daysOld) {
        int count = cleanupOldReports(DEFAULT_REPORT_DIR, daysOld);
        count += cleanupOldReports(DEFAULT_SCREENSHOT_DIR, daysOld);
        return count;
    }
}