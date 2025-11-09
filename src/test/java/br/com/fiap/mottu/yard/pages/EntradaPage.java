package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EntradaPage {
    private WebDriver driver;
    private By inputPlaca = By.id("placa-entrada");
    private By btnEntrada = By.id("btn-registrar-entrada");

    public EntradaPage(WebDriver driver){ this.driver = driver; }

    public void open(String baseUrl){
        driver.get(baseUrl + "/controle-entrada"); // ajuste se rota diferente
    }

    public void registrarEntrada(String placa){
        driver.findElement(inputPlaca).sendKeys(placa);
        driver.findElement(btnEntrada).click();
    }
}
