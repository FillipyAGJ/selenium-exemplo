package org.example.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.example.core.DriverFactory;

public class Hooks {
    @Before
    public void setUp() {
        DriverFactory.iniciarDriver();
    }

    @After
    public void tearDown() {
        WebDriver driver = DriverFactory.getDriver();
        if (driver != null) {
            DriverFactory.fecharDriver();
        }
    }
}