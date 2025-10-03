package org.example.steps;


import io.cucumber.java.pt.E;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.example.pages.InventarioPage;
import org.example.pages.LoginPage;
import org.junit.jupiter.api.Assertions;

public class LoginSteps {

    private LoginPage loginPage;
    private InventarioPage inventarioPage;

    public LoginSteps() {
        this.loginPage = new LoginPage();
        this.inventarioPage = new InventarioPage();
    }

    @Dado("o usuário está na página de login")
    public void oUsuarioEstaNaPaginaDeLogin() {
        loginPage.abrir();
    }

    @Quando("ele insere o usuário {string} e a senha {string}")
    public void eleInsereOUsuarioEASenha(String usuario, String senha) {
        loginPage.preencherUsuario(usuario)
                .preencherSenha(senha);
    }

    @E("clica no botão de login")
    public void clicaNoBotaoDeLogin() {
        loginPage.clicarEntrar();
    }

    @Entao("o sistema exibe a página de inventário")
    public void oSistemaExibeAPaginaDeInventario() throws InterruptedException {
        boolean paginaCarregada = inventarioPage.paginaCarregada();
        Thread.sleep(5000);
        Assertions.assertTrue(paginaCarregada, "A página de inventário não foi carregada após o login.");
    }
}
