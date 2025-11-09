package tests;

import org.junit.jupiter.api.Test;
import pages.DashboardPage;
import utils.BaseTest;

public class DashboardRealTimeTest extends BaseTest {

    @Test
    public void testDashboardAtualiza() throws InterruptedException {
        DashboardPage dash = new DashboardPage(driver);
        dash.open(baseUrl);
        // o ideal: antes de rodar, disparar um evento que marque vaga como ocupada.
        // aqui só verificamos se texto 'Ocupado' aparece (se IoT/simulador estiver ativo)
        Thread.sleep(4000);
        assert dash.existeTextoOcupado();
    }
}
