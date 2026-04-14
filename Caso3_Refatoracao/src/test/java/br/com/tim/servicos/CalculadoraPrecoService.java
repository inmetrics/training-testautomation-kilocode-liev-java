package br.com.tim.servicos;

import java.util.HashMap;
import java.util.Map;

/**
 * Serviço para cálculos relacionados a preços e descontos
 */
public class CalculadoraPrecoService {
    
    private static final Map<String, Double> IMPOSTOS_POR_ESTADO = new HashMap<>();
    
    static {
        IMPOSTOS_POR_ESTADO.put("SP", 0.18);
        IMPOSTOS_POR_ESTADO.put("RJ", 0.20);
        IMPOSTOS_POR_ESTADO.put("MG", 0.17);
        IMPOSTOS_POR_ESTADO.put("RS", 0.17);
        IMPOSTOS_POR_ESTADO.put("PR", 0.16);
        // Outros estados...
    }
    
    /**
     * Calcula o preço final com impostos
     * @param precoBase Preço base do produto
     * @param estado Estado para cálculo do imposto
     * @return Preço com impostos
     */
    public double calcularPrecoComImpostos(double precoBase, String estado) {
        Double aliquota = IMPOSTOS_POR_ESTADO.getOrDefault(estado.toUpperCase(), 0.15);
        return precoBase * (1 + aliquota);
    }
    
    /**
     * Calcula o preço com desconto
     * @param precoBase Preço base do produto
     * @param percentualDesconto Percentual de desconto
     * @return Preço com desconto
     */
    public double calcularPrecoComDesconto(double precoBase, double percentualDesconto) {
        return precoBase * (1 - (percentualDesconto / 100));
    }
    
    /**
     * Calcula o valor do frete
     * @param valorCompra Valor total da compra
     * @param distanciaKm Distância em quilômetros
     * @param isPrimeCliente Se o cliente é Prime
     * @return Valor do frete
     */
    public double calcularFrete(double valorCompra, double distanciaKm, boolean isPrimeCliente) {
        double valorFrete = 0.0;
        
        if (valorCompra < 100.0) {
            valorFrete = 15.0;
        } else if (valorCompra < 200.0) {
            valorFrete = 10.0;
        }
        
        // Adicional por distância
        if (distanciaKm > 50) {
            valorFrete += (distanciaKm - 50) * 0.1;
        }
        
        // Desconto para clientes Prime
        if (isPrimeCliente) {
            valorFrete *= 0.5;
        }
        
        return valorFrete;
    }
    
    
    /**
     * Formata um valor monetário para exibição
     * @param valor Valor a ser formatado
     * @return String formatada com o valor monetário
     */
    public String formatarValorMonetario(double valor) {
        return String.format("R$ %.2f", valor).replace(".", ",");
    }
    
    /**
     * Calcula o valor de cada parcela
     * @param valorTotal Valor total
     * @param numeroParcelas Número de parcelas
     * @return Valor de cada parcela
     */
    public double calcularValorParcela(double valorTotal, int numeroParcelas) {
        return valorTotal / numeroParcelas;
    }
    
    /**
     * Formata o valor parcelado para exibição
     * @param valorTotal Valor total
     * @param numeroParcelas Número de parcelas
     * @return String formatada com o valor parcelado
     */
    public String formatarValorParcelado(double valorTotal, int numeroParcelas) {
        double valorParcela = calcularValorParcela(valorTotal, numeroParcelas);
        return String.format("%dx de %s", numeroParcelas, formatarValorMonetario(valorParcela));
    }
}