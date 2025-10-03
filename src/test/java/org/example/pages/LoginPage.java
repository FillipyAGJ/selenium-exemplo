package org.example.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage{
    private final String url = "https://www.saucedemo.com/";

    private final By campoUsuario = By.id("user-name");
    private final By campoSenha = By.id("password");
    private final By botaoLogin = By.id("login-button");
    private final By mensagemErro = By.cssSelector("[data-test='error']");

    public LoginPage abrir() {
        driver.get(url);
        return this;
    }

    public LoginPage preencherUsuario(String usuario) {
        digitar(campoUsuario, usuario);
        return this;
    }

    public LoginPage preencherSenha(String senha) {
        digitar(campoSenha, senha);
        return this;
    }

    public void clicarEntrar() {
        clicar(botaoLogin);
    }

    public String lerErro() {
        return obterTexto(mensagemErro);
    }
}
