package test.java.br.com.saucedemo.utils;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.stream.Collectors;

/**
 * Classe utilitária para manipulação de arquivos
 */
public class FileUtils {

    /**
     * Lê o conteúdo de um arquivo como string
     * 
     * @param filePath Caminho do arquivo
     * @return Conteúdo do arquivo
     * @throws IOException Se ocorrer um erro de I/O
     */
    public static String readFileAsString(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        return Files.readString(path, StandardCharsets.UTF_8);
    }

    /**
     * Lê o conteúdo de um arquivo como lista de linhas
     * 
     * @param filePath Caminho do arquivo
     * @return Lista de linhas do arquivo
     * @throws IOException Se ocorrer um erro de I/O
     */
    public static List<String> readFileAsLines(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        return Files.readAllLines(path, StandardCharsets.UTF_8);
    }

    /**
     * Escreve uma string em um arquivo
     * 
     * @param filePath Caminho do arquivo
     * @param content  Conteúdo a ser escrito
     * @param append   Se true, anexa ao arquivo existente; se false, sobrescreve
     * @throws IOException Se ocorrer um erro de I/O
     */
    public static void writeStringToFile(String filePath, String content, boolean append) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, append))) {
            writer.write(content);
        }
    }

    /**
     * Escreve uma lista de linhas em um arquivo
     * 
     * @param filePath Caminho do arquivo
     * @param lines    Lista de linhas a serem escritas
     * @param append   Se true, anexa ao arquivo existente; se false, sobrescreve
     * @throws IOException Se ocorrer um erro de I/O
     */
    public static void writeLinesToFile(String filePath, List<String> lines, boolean append) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, append))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        }
    }

    /**
     * Cria um diretório se ele não existir
     * 
     * @param dirPath Caminho do diretório
     * @return true se o diretório foi criado ou já existia
     */
    public static boolean createDirectoryIfNotExists(String dirPath) {
        File dir = new File(dirPath);
        if (!dir.exists()) {
            return dir.mkdirs();
        }
        return true;
    }

    /**
     * Verifica se um arquivo existe
     * 
     * @param filePath Caminho do arquivo
     * @return true se o arquivo existe
     */
    public static boolean fileExists(String filePath) {
        File file = new File(filePath);
        return file.exists() && file.isFile();
    }

    /**
     * Verifica se um diretório existe
     * 
     * @param dirPath Caminho do diretório
     * @return true se o diretório existe
     */
    public static boolean directoryExists(String dirPath) {
        File dir = new File(dirPath);
        return dir.exists() && dir.isDirectory();
    }

    /**
     * Deleta um arquivo
     * 
     * @param filePath Caminho do arquivo
     * @return true se o arquivo foi deletado com sucesso
     */
    public static boolean deleteFile(String filePath) {
        File file = new File(filePath);
        return file.delete();
    }

    /**
     * Deleta um diretório e seu conteúdo
     * 
     * @param dirPath Caminho do diretório
     * @return true se o diretório foi deletado com sucesso
     */
    public static boolean deleteDirectory(String dirPath) {
        File dir = new File(dirPath);
        if (dir.exists()) {
            File[] files = dir.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isDirectory()) {
                        deleteDirectory(file.getAbsolutePath());
                    } else {
                        file.delete();
                    }
                }
            }
        }
        return dir.delete();
    }

    /**
     * Lista arquivos em um diretório
     * 
     * @param dirPath Caminho do diretório
     * @return Lista de arquivos
     */
    public static List<File> listFiles(String dirPath) {
        List<File> fileList = new ArrayList<>();
        File dir = new File(dirPath);
        
        if (dir.exists() && dir.isDirectory()) {
            File[] files = dir.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isFile()) {
                        fileList.add(file);
                    }
                }
            }
        }
        
        return fileList;
    }

    /**
     * Lista arquivos em um diretório com um filtro de extensão
     * 
     * @param dirPath   Caminho do diretório
     * @param extension Extensão do arquivo (ex: ".txt")
     * @return Lista de arquivos com a extensão especificada
     */
    public static List<File> listFilesByExtension(String dirPath, String extension) {
        List<File> allFiles = listFiles(dirPath);
        return allFiles.stream()
                .filter(file -> file.getName().toLowerCase().endsWith(extension.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Copia um arquivo
     * 
     * @param sourcePath Caminho do arquivo de origem
     * @param targetPath Caminho do arquivo de destino
     * @throws IOException Se ocorrer um erro de I/O
     */
    public static void copyFile(String sourcePath, String targetPath) throws IOException {
        try (InputStream in = new FileInputStream(sourcePath);
             OutputStream out = new FileOutputStream(targetPath)) {
            
            byte[] buffer = new byte[8192];
            int length;
            while ((length = in.read(buffer)) > 0) {
                out.write(buffer, 0, length);
            }
        }
    }

    /**
     * Move um arquivo
     * 
     * @param sourcePath Caminho do arquivo de origem
     * @param targetPath Caminho do arquivo de destino
     * @return true se o arquivo foi movido com sucesso
     */
    public static boolean moveFile(String sourcePath, String targetPath) {
        File sourceFile = new File(sourcePath);
        File targetFile = new File(targetPath);
        
        // Cria o diretório de destino se não existir
        File targetDir = targetFile.getParentFile();
        if (targetDir != null && !targetDir.exists()) {
            targetDir.mkdirs();
        }
        
        return sourceFile.renameTo(targetFile);
    }

    /**
     * Obtém a extensão de um arquivo
     * 
     * @param fileName Nome do arquivo
     * @return Extensão do arquivo
     */
    public static String getFileExtension(String fileName) {
        int dotIndex = fileName.lastIndexOf('.');
        if (dotIndex > 0 && dotIndex < fileName.length() - 1) {
            return fileName.substring(dotIndex + 1).toLowerCase();
        }
        return "";
    }

    /**
     * Obtém o nome do arquivo sem a extensão
     * 
     * @param fileName Nome do arquivo
     * @return Nome do arquivo sem extensão
     */
    public static String getFileNameWithoutExtension(String fileName) {
        int dotIndex = fileName.lastIndexOf('.');
        if (dotIndex > 0) {
            return fileName.substring(0, dotIndex);
        }
        return fileName;
    }

    /**
     * Carrega um arquivo de propriedades
     * 
     * @param filePath Caminho do arquivo de propriedades
     * @return Objeto Properties carregado
     * @throws IOException Se ocorrer um erro de I/O
     */
    public static Properties loadProperties(String filePath) throws IOException {
        Properties properties = new Properties();
        try (FileInputStream fis = new FileInputStream(filePath)) {
            properties.load(fis);
        }
        return properties;
    }

    /**
     * Salva um objeto Properties em um arquivo
     * 
     * @param properties Objeto Properties
     * @param filePath   Caminho do arquivo
     * @param comments   Comentários a serem incluídos no arquivo
     * @throws IOException Se ocorrer um erro de I/O
     */
    public static void saveProperties(Properties properties, String filePath, String comments) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(filePath)) {
            properties.store(fos, comments);
        }
    }

    /**
     * Busca por um texto em um arquivo
     * 
     * @param filePath Caminho do arquivo
     * @param searchText Texto a ser buscado
     * @return true se o texto for encontrado
     * @throws IOException Se ocorrer um erro de I/O
     */
    public static boolean searchInFile(String filePath, String searchText) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains(searchText)) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Obtém o tamanho de um arquivo em bytes
     * 
     * @param filePath Caminho do arquivo
     * @return Tamanho do arquivo em bytes
     */
    public static long getFileSize(String filePath) {
        File file = new File(filePath);
        return file.length();
    }

    /**
     * Formata o tamanho de um arquivo para uma string legível
     * 
     * @param size Tamanho em bytes
     * @return String formatada (ex: "1.5 MB")
     */
    public static String formatFileSize(long size) {
        if (size <= 0) {
            return "0 B";
        }
        
        final String[] units = new String[] { "B", "KB", "MB", "GB", "TB" };
        int digitGroups = (int) (Math.log10(size) / Math.log10(1024));
        
        return String.format("%.1f %s", size / Math.pow(1024, digitGroups), units[digitGroups]);
    }
}