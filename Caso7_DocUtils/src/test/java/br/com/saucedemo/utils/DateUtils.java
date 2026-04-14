package test.java.br.com.saucedemo.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

/**
 * Classe utilitária para manipulação de datas
 */
public class DateUtils {

    private static final String DEFAULT_DATE_FORMAT = "dd/MM/yyyy";
    

    /**
     * Converte uma string para um objeto Date
     * 
     * @param dateStr String contendo a data
     * @param format  Formato da data (ex: "dd/MM/yyyy")
     * @return Objeto Date
     * @throws ParseException se a string não puder ser convertida
     */
    public static Date stringToDate(String dateStr, String format) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat(format);
        sdf.setLenient(false);
        return sdf.parse(dateStr);
    }

    /**
     * Converte uma string para um objeto Date usando o formato padrão (dd/MM/yyyy)
     * 
     * @param dateStr String contendo a data
     * @return Objeto Date
     * @throws ParseException se a string não puder ser convertida
     */
    public static Date stringToDate(String dateStr) throws ParseException {
        return stringToDate(dateStr, DEFAULT_DATE_FORMAT);
    }

    /**
     * Converte um objeto Date para string
     * 
     * @param date   Objeto Date a ser convertido
     * @param format Formato da data (ex: "dd/MM/yyyy")
     * @return String formatada
     */
    public static String dateToString(Date date, String format) {
        if (date == null) {
            return "";
        }
        SimpleDateFormat sdf = new SimpleDateFormat(format);
        return sdf.format(date);
    }

    /**
     * Converte um objeto Date para string usando o formato padrão (dd/MM/yyyy)
     * 
     * @param date Objeto Date a ser convertido
     * @return String formatada
     */
    public static String dateToString(Date date) {
        return dateToString(date, DEFAULT_DATE_FORMAT);
    }

    /**
     * Adiciona ou subtrai dias de uma data
     * 
     * @param date Objeto Date base
     * @param days Número de dias a adicionar (positivo) ou subtrair (negativo)
     * @return Nova data com os dias adicionados/subtraídos
     */
    public static Date addDays(Date date, int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_MONTH, days);
        return calendar.getTime();
    }

    /**
     * Retorna a data atual como string no formato especificado
     * 
     * @param format Formato da data
     * @return Data atual formatada
     */
    public static String getCurrentDateAsString(String format) {
        return dateToString(new Date(), format);
    }

    /**
     * Retorna a data atual como string no formato padrão (dd/MM/yyyy)
     * 
     * @return Data atual formatada
     */
    public static String getCurrentDateAsString() {
        return getCurrentDateAsString(DEFAULT_DATE_FORMAT);
    }

    /**
     * Converte LocalDate para Date
     * 
     * @param localDate LocalDate a ser convertido
     * @return Objeto Date
     */
    public static Date localDateToDate(LocalDate localDate) {
        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    /**
     * Converte LocalDateTime para Date
     * 
     * @param localDateTime LocalDateTime a ser convertido
     * @return Objeto Date
     */
    public static Date localDateTimeToDate(LocalDateTime localDateTime) {
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

    /**
     * Converte Date para LocalDate
     * 
     * @param date Date a ser convertido
     * @return Objeto LocalDate
     */
    public static LocalDate dateToLocalDate(Date date) {
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    /**
     * Converte Date para LocalDateTime
     * 
     * @param date Date a ser convertido
     * @return Objeto LocalDateTime
     */
    public static LocalDateTime dateToLocalDateTime(Date date) {
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
    }

    /**
     * Formata um LocalDate para string
     * 
     * @param localDate LocalDate a ser formatado
     * @param pattern   Padrão de formatação
     * @return String formatada
     */
    public static String formatLocalDate(LocalDate localDate, String pattern) {
        if (localDate == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return localDate.format(formatter);
    }

    /**
     * Formata um LocalDateTime para string
     * 
     * @param localDateTime LocalDateTime a ser formatado
     * @param pattern      Padrão de formatação
     * @return String formatada
     */
    public static String formatLocalDateTime(LocalDateTime localDateTime, String pattern) {
        if (localDateTime == null) {
            return "";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return localDateTime.format(formatter);
    }

    /**
     * Verifica se uma data está entre duas outras datas
     * 
     * @param date      Data a ser verificada
     * @param startDate Data inicial
     * @param endDate   Data final
     * @return true se a data estiver entre as datas inicial e final (inclusive)
     */
    public static boolean isBetween(Date date, Date startDate, Date endDate) {
        return (date.equals(startDate) || date.after(startDate)) && 
               (date.equals(endDate) || date.before(endDate));
    }
}