package com.lab.app.inkafarma_tests;

import com.lab.app.pages.InkafarmaCheckoutPage;
import com.lab.app.pages.InkafarmaHomePage;
import com.lab.app.pages.InkafarmaLoginPage;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class InkafarmaTest {
    private WebDriver driver;
    private InkafarmaLoginPage loginPage;
    private InkafarmaHomePage homePage;
    private InkafarmaCheckoutPage checkoutPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://inkafarma.pe/");

        loginPage = new InkafarmaLoginPage(driver);
        homePage = new InkafarmaHomePage(driver);
        checkoutPage = new InkafarmaCheckoutPage(driver);
    }

    @Test
    @DisplayName("Flujo de Venta Final Inkafarma (Happy Path)")
    public void testFlujoVentaCompleto() throws InterruptedException {
        System.out.println("Ejecutando Flujo Principal...");

        loginPage.iniciarSesion("jackpadmore1@gmail.com", "1Elnumero1");
        Thread.sleep(5000);

        homePage.buscarProductoYIrACarrito("shampo");
        Thread.sleep(3000);

        checkoutPage.confirmarPedido();

        Assertions.assertTrue(checkoutPage.verificarPasarelaDePagoAbierta(),
                "ERROR: No se activó la pasarela de pago final.");

        System.out.println("Flujo Principal completado con éxito.");
    }

    @Test
    @DisplayName("Prueba Negativa: Intento de Login Fallido")
    public void testLoginFallido() throws InterruptedException {
        System.out.println("Ejecutando Prueba Negativa...");

        loginPage.iniciarSesion("correo_falso_idat@test.com", "ClaveIncorrecta999");
        Thread.sleep(2000);

        Assertions.assertTrue(loginPage.validarMensajeError(),
                "ERROR (Prueba Negativa): El sistema no mostró el mensaje de error de credenciales.");

        System.out.println("Prueba Negativa exitosa: Sistema bloqueó el acceso.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}