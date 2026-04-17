package com.lab.app.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class InkafarmaLoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By btnAbrirModalLogin = By.id("lb--open-login-modal");
    private By btnOpcionCorreo = By.xpath("//*[@id=\"core-main-login-modal\"]/fp-sub-section-container/div/div[2]/div[5]/div/fp-button-outline/fp-button/button");
    private By inputEmail = By.id("ctrl--login-email");
    private By inputPassword = By.id("ctrl--login-password");
    private By btnIngresar = By.id("btn--login-email");

    // Selector para el mensaje de error de validación
    private By msjErrorLogin = By.cssSelector("fp-form-errors, .error-message, [class*='error']");

    public InkafarmaLoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void iniciarSesion(String email, String password) {
        wait.until(ExpectedConditions.elementToBeClickable(btnAbrirModalLogin)).click();
        wait.until(ExpectedConditions.elementToBeClickable(btnOpcionCorreo)).click();

        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(inputEmail));
        emailField.clear();
        emailField.sendKeys(email);

        driver.findElement(inputPassword).sendKeys(password);
        driver.findElement(btnIngresar).click();
    }

    public boolean validarMensajeError() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            return shortWait.until(ExpectedConditions.visibilityOfElementLocated(msjErrorLogin)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}