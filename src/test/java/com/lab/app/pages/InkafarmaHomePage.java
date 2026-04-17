package com.lab.app.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class InkafarmaHomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By inputBuscador = By.id("ctrl-product-searcher");
    private By btnAgregarProducto = By.xpath("//*[@id='012363']//button");
    private By iconoMiniCarrito = By.id("lb--open-mini-cart");
    private By btnIrAlCarrito = By.id("btn--go-to-cart");
    private By btnIrAlCheckout = By.id("btn--go-to-checkout");

    public InkafarmaHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void buscarProductoYIrACarrito(String textoBusqueda) throws InterruptedException {
        // 1. Búsqueda
        WebElement buscador = wait.until(ExpectedConditions.elementToBeClickable(inputBuscador));
        buscador.clear();
        buscador.sendKeys(textoBusqueda);
        buscador.sendKeys(Keys.ENTER);

        Thread.sleep(4000);

        // 2. Scroll y Clic con JS para el producto
        WebElement btnAgregar = wait.until(ExpectedConditions.presenceOfElementLocated(btnAgregarProducto));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", btnAgregar);
        Thread.sleep(1500);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnAgregar);

        Thread.sleep(3000);

        // 3. Subir la pantalla
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
        Thread.sleep(1500);

        // 4. Abrir mini carrito forzado con JS
        WebElement miniCarrito = wait.until(ExpectedConditions.presenceOfElementLocated(iconoMiniCarrito));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", miniCarrito);

        // Pausa clave: Dejamos que la animación del panel lateral termine de abrirse
        Thread.sleep(2000);

        // 5. Clic en Ir al carrito forzado con JS
        WebElement btnCarrito = wait.until(ExpectedConditions.presenceOfElementLocated(btnIrAlCarrito));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btnCarrito);

        // Pausa para que cambie la pantalla
        Thread.sleep(2000);

        // 6. Clic en Ir a pagar forzado con JS
        WebElement checkoutBtn = wait.until(ExpectedConditions.presenceOfElementLocated(btnIrAlCheckout));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkoutBtn);
    }
}