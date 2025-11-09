package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MotosPage {
    private WebDriver driver;
    private By btnNovo = By.id("btn-novo-veiculo");
    private By inputPlaca = By.id("placa");
    private By inputModelo = By.id("modelo");
    private By inputCor = By.id("cor");
    private By btnSalvar = By.id("btn-salvar-veiculo");

    public MotosPage(WebDriver driver){ this.driver = driver; }

    public void open(String baseUrl){
        driver.get(baseUrl + "/motos");
    }

    public void clicarNovo(){ driver.findElement(btnNovo).click(); }
    public void preencherPlaca(String placa){ driver.findElement(inputPlaca).sendKeys(placa); }
    public void preencherModelo(String modelo){ driver.findElement(inputModelo).sendKeys(modelo); }
    public void preencherCor(String cor){ driver.findElement(inputCor).sendKeys(cor); }
    public void salvar(){ driver.findElement(btnSalvar).click(); }
}
