package org.example.pages;

import org.example.core.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {
    protected WebDriver driver;

    public BasePage() {
        this.driver = DriverFactory.getDriver();
    }

    protected WebElement encontrar(By locator) {
        return driver.findElement(locator);
    }

    protected void clicar(By locator) {
        encontrar(locator).click();
    }

    protected void digitar(By locator, String texto) {
        WebElement el = encontrar(locator);
        el.clear();
        el.sendKeys(texto);
    }

    protected String obterTexto(By locator) {
        return encontrar(locator).getText();
    }

    public String obterTituloPagina() {
        return driver.getTitle();
    }
}
