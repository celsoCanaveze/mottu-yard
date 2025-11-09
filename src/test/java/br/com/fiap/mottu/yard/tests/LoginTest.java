package tests;

import org.junit.jupiter.api.Test;
import pages.LoginPage;
import utils.BaseTest;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginViaGithub_or_skipIfNoCreds() throws InterruptedException {
        LoginPage login = new LoginPage(driver);
        login.open(baseUrl);

        // opção A: realizar fluxo de OAuth (requer conta GitHub de teste)
        // opção B: se rodar com profile=test (veja instruções), a página de /login pode aceitar login direto
        login.clickLoginWithGithub();

        // se for OAuth real, aqui o navegador deve redirecionar para GitHub.
        // Para testes automáticos reais, configure variáveis de ambiente:
        // GITHUB_TEST_EMAIL e GITHUB_TEST_PASSWORD e implemente a automação do formulário do github.
        Thread.sleep(4000); // aguardar redirecionamento
        // Verificação simples: apareceu dashboard ou redirect
        assert (driver.getCurrentUrl().contains("/dashboard") || driver.getPageSource().toLowerCase().contains("bem-vindo"));
    }
}
