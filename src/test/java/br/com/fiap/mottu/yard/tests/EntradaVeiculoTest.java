package tests;

import org.junit.jupiter.api.Test;
import pages.EntradaPage;
import utils.BaseTest;

public class EntradaVeiculoTest extends BaseTest {

    @Test
    public void testRegistrarEntrada() throws InterruptedException {
        EntradaPage entrada = new EntradaPage(driver);
        entrada.open(baseUrl);
        Thread.sleep(1000);
        entrada.registrarEntrada("AUTOTEST1234"); // coloque placa existente ou que foi cadastrada
        Thread.sleep(1000);
        assert driver.getPageSource().contains("Entrada registrada") || driver.getPageSource().contains("registrado");
    }
}
