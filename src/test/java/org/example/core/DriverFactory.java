package org.example.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    public static void iniciarDriver() {
        if (DRIVER.get() == null) {
            ChromeOptions options = new ChromeOptions();

            // Boas práticas de inicialização
            options.addArguments("--start-maximized");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--no-sandbox");

            // Usa o ChromeDriver já disponível no PATH do sistema
            DRIVER.set(new ChromeDriver(options));
        }
    }

    public static WebDriver getDriver() {
        if (DRIVER.get() == null) {
            iniciarDriver();
        }
        return DRIVER.get();
    }

    public static void fecharDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }
}