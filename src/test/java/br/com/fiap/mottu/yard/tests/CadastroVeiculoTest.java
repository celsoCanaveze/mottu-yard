package tests;

import org.junit.jupiter.api.Test;
import pages.MotosPage;
import utils.BaseTest;

public class CadastroVeiculoTest extends BaseTest {

    @Test
    public void testCadastroVeiculo() throws InterruptedException {
        MotosPage motos = new MotosPage(driver);
        motos.open(baseUrl);
        // se estiver protegido por auth, rode com profile=test ou faça login primeiro
        Thread.sleep(1000);
        motos.clicarNovo();
        motos.preencherPlaca("AUTOTEST" + System.currentTimeMillis()%10000);
        motos.preencherModelo("Honda CG Test");
        motos.preencherCor("Preto");
        motos.salvar();

        // validação simples: verificar mensagem de sucesso na página
        Thread.sleep(1000);
        assert driver.getPageSource().contains("salvo") || driver.getPageSource().contains("cadastrado");
    }
}
