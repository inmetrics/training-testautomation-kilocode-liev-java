package test.java.br.com.saucedemo.utils;

import java.text.Normalizer;
import java.util.Random;
import java.util.regex.Pattern;

/**
 * Classe utilitária para manipulação de strings
 */
public class StringUtils {

    private static final Random RANDOM = new Random();

    /**
     * Verifica se uma string é nula ou vazia
     * 
     * @param str String a ser verificada
     * @return true se a string for nula ou vazia
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * Verifica se uma string não é nula nem vazia
     * 
     * @param str String a ser verificada
     * @return true se a string não for nula nem vazia
     */
    public static boolean isNotEmpty(String str) {
        return !isEmpty(str);
    }

    /**
     * Remove acentos de uma string
     * 
     * @param str String com acentos
     * @return String sem acentos
     */
    public static String removeAccents(String str) {
        if (str == null) {
            return null;
        }
        String normalized = Normalizer.normalize(str, Normalizer.Form.NFD);
        Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        return pattern.matcher(normalized).replaceAll("");
    }

    /**
     * Capitaliza a primeira letra de cada palavra em uma string
     * 
     * @param str String a ser capitalizada
     * @return String com a primeira letra de cada palavra em maiúsculo
     */
    public static String capitalize(String str) {
        if (isEmpty(str)) {
            return str;
        }
        
        StringBuilder result = new StringBuilder();
        String[] words = str.toLowerCase().split("\\s");
        
        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)))
                      .append(word.substring(1))
                      .append(" ");
            }
        }
        
        return result.toString().trim();
    }

    /**
     * Gera uma string aleatória com o tamanho especificado
     * 
     * @param length Tamanho da string
     * @return String aleatória
     */
    public static String generateRandomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < length; i++) {
            int index = RANDOM.nextInt(chars.length());
            sb.append(chars.charAt(index));
        }
        
        return sb.toString();
    }

    /**
     * Gera um CPF válido aleatório
     * 
     * @return CPF válido no formato XXX.XXX.XXX-XX
     */
    public static String generateRandomCPF() {
        int[] cpf = new int[9];
        
        // Gera os 9 primeiros dígitos aleatórios
        for (int i = 0; i < 9; i++) {
            cpf[i] = RANDOM.nextInt(10);
        }
        
        // Calcula o primeiro dígito verificador
        int sum = 0;
        for (int i = 0; i < 9; i++) {
            sum += cpf[i] * (10 - i);
        }
        
        int remainder = sum % 11;
        int firstDigit = (remainder < 2) ? 0 : 11 - remainder;
        
        // Calcula o segundo dígito verificador
        sum = 0;
        for (int i = 0; i < 9; i++) {
            sum += cpf[i] * (11 - i);
        }
        sum += firstDigit * 2;
        
        remainder = sum % 11;
        int secondDigit = (remainder < 2) ? 0 : 11 - remainder;
        
        // Formata o CPF
        return String.format("%d%d%d.%d%d%d.%d%d%d-%d%d",
                cpf[0], cpf[1], cpf[2],
                cpf[3], cpf[4], cpf[5],
                cpf[6], cpf[7], cpf[8],
                firstDigit, secondDigit);
    }

    /**
     * Gera um CNPJ válido aleatório
     * 
     * @return CNPJ válido no formato XX.XXX.XXX/XXXX-XX
     */
    public static String generateRandomCNPJ() {
        int[] cnpj = new int[12];
        
        // Gera os 12 primeiros dígitos aleatórios
        for (int i = 0; i < 12; i++) {
            cnpj[i] = RANDOM.nextInt(10);
        }
        
        // Calcula o primeiro dígito verificador
        int sum = 0;
        int[] weight = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
        
        for (int i = 0; i < 12; i++) {
            sum += cnpj[i] * weight[i];
        }
        
        int remainder = sum % 11;
        int firstDigit = (remainder < 2) ? 0 : 11 - remainder;
        
        // Calcula o segundo dígito verificador
        sum = 0;
        weight = new int[]{6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
        
        for (int i = 0; i < 12; i++) {
            sum += cnpj[i] * weight[i];
        }
        sum += firstDigit * weight[12];
        
        remainder = sum % 11;
        int secondDigit = (remainder < 2) ? 0 : 11 - remainder;
        
        // Formata o CNPJ
        return String.format("%d%d.%d%d%d.%d%d%d/%d%d%d%d-%d%d",
                cnpj[0], cnpj[1], cnpj[2], cnpj[3], cnpj[4],
                cnpj[5], cnpj[6], cnpj[7], cnpj[8], cnpj[9],
                cnpj[10], cnpj[11], firstDigit, secondDigit);
    }

    /**
     * Trunca uma string para o tamanho máximo especificado
     * 
     * @param str        String a ser truncada
     * @param maxLength  Tamanho máximo
     * @param addEllipsis Se true, adiciona "..." ao final da string truncada
     * @return String truncada
     */
    public static String truncate(String str, int maxLength, boolean addEllipsis) {
        if (str == null || str.length() <= maxLength) {
            return str;
        }
        
        String truncated = str.substring(0, maxLength);
        return addEllipsis ? truncated + "..." : truncated;
    }

    /**
     * Extrai apenas os dígitos de uma string
     * 
     * @param str String contendo dígitos e outros caracteres
     * @return String contendo apenas os dígitos
     */
    public static String extractDigits(String str) {
        if (isEmpty(str)) {
            return "";
        }
        return str.replaceAll("\\D", "");
    }

    /**
     * Formata um número de telefone
     * 
     * @param phone Número de telefone (apenas dígitos)
     * @return Telefone formatado
     */
    public static String formatPhone(String phone) {
        if (isEmpty(phone)) {
            return "";
        }
        
        String digits = extractDigits(phone);
        
        if (digits.length() == 8) {
            return digits.substring(0, 4) + "-" + digits.substring(4);
        } else if (digits.length() == 9) {
            return digits.substring(0, 5) + "-" + digits.substring(5);
        } else if (digits.length() == 10) {
            return "(" + digits.substring(0, 2) + ") " + 
                   digits.substring(2, 6) + "-" + 
                   digits.substring(6);
        } else if (digits.length() == 11) {
            return "(" + digits.substring(0, 2) + ") " + 
                   digits.substring(2, 7) + "-" + 
                   digits.substring(7);
        }
        
        return phone;
    }
}