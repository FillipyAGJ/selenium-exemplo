package org.example.pages;

import org.openqa.selenium.By;

public class InventarioPage extends BasePage{
    private final By tituloProdutos = By.cssSelector(".title");

    public boolean paginaCarregada() {
        return obterTexto(tituloProdutos).equalsIgnoreCase("Products");
    }
}
