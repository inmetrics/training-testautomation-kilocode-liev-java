package br.com.tim.pageobjects;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Classe base para todos os Page Objects do projeto
 * Contém métodos comuns que podem ser reutilizados em todas as páginas
 */
public class BasePage extends PageObject {

    /**
     * Aguarda até que um elemento esteja visível na página
     * @param element Elemento a ser aguardado
     * @param timeoutInSeconds Tempo máximo de espera em segundos
     * @return O elemento quando estiver visível
     */
    public WebElementFacade aguardarElementoVisivel(WebElementFacade element, int timeoutInSeconds) {
        withTimeoutOf(Duration.ofSeconds(timeoutInSeconds)).waitFor(element);
        return element;
    }

    /**
     * Aguarda até que um elemento esteja clicável na página
     * @param element Elemento a ser aguardado
     * @param timeoutInSeconds Tempo máximo de espera em segundos
     * @return O elemento quando estiver clicável
     */
    public WebElementFacade aguardarElementoClicavel(WebElementFacade element, int timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(timeoutInSeconds));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        return element;
    }

    /**
     * Realiza rolagem até o elemento ficar visível
     * @param element Elemento até o qual será feita a rolagem
     */
    public void rolarAteElemento(WebElementFacade element) {
        ((JavascriptExecutor) getDriver()).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    /**
     * Verifica se um elemento está presente na página
     * @param by Localizador do elemento
     * @return true se o elemento estiver presente, false caso contrário
     */
    public boolean elementoEstaPresente(By by) {
        return !findAll(by).isEmpty();
    }

    /**
     * Limpa o campo e insere o texto
     * @param element Campo onde o texto será inserido
     * @param texto Texto a ser inserido
     */
    public void limparEInserirTexto(WebElementFacade element, String texto) {
        element.clear();
        element.sendKeys(texto);
    }

    /**
     * Obtém o texto de um elemento
     * @param element Elemento do qual o texto será extraído
     * @return O texto do elemento
     */
    public String obterTexto(WebElementFacade element) {
        return element.getText();
    }

    /**
     * Obtém o valor de um atributo de um elemento
     * @param element Elemento do qual o atributo será extraído
     * @param atributo Nome do atributo
     * @return O valor do atributo
     */
    public String obterAtributo(WebElementFacade element, String atributo) {
        return element.getAttribute(atributo);
    }

    /**
     * Clica em um elemento após aguardar que esteja clicável
     * @param element Elemento a ser clicado
     */
    public void clicarElemento(WebElementFacade element) {
        aguardarElementoClicavel(element, 10).click();
    }

    /**
     * Seleciona uma opção em um dropdown pelo texto visível
     * @param element Elemento dropdown
     * @param texto Texto da opção a ser selecionada
     */
    public void selecionarOpcaoPorTexto(WebElementFacade element, String texto) {
        element.selectByVisibleText(texto);
    }

    /**
     * Seleciona uma opção em um dropdown pelo valor
     * @param element Elemento dropdown
     * @param valor Valor da opção a ser selecionada
     */
    public void selecionarOpcaoPorValor(WebElementFacade element, String valor) {
        element.selectByValue(valor);
    }
    
    /**
     * Verifica se um elemento está visível na página pelo ID
     * @param id ID do elemento
     * @return true se o elemento estiver visível, false caso contrário
     */
    public boolean elementoEstaVisivel(String id) {
        try {
            return find(By.id(id)).isVisible();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Formata um valor monetário para exibição
     * Este método será refatorado para uma classe de utilidades
     * @param valor Valor a ser formatado
     * @return String formatada com o valor monetário
     */
    public String formatarValorMonetario(double valor) {
        return String.format("R$ %.2f", valor).replace(".", ",");
    }
}