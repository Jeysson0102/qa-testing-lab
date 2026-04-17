package com.lab.app.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class InkafarmaCheckoutPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By btnFinalizarCompra = By.id("btn--finish-purchase");
    private By iframePasarelaPago = By.xpath("//fp-checkout-epago-modal");

    public InkafarmaCheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void confirmarPedido() {
        WebElement btnFinalizar = wait.until(ExpectedConditions.elementToBeClickable(btnFinalizarCompra));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnFinalizar);
    }

    public boolean verificarPasarelaDePagoAbierta() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(iframePasarelaPago)).isDisplayed();
    }
}