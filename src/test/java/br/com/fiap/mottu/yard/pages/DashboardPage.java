package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
    private WebDriver driver;
    private By vagaStatus = By.cssSelector(".vaga-status"); // ajuste conforme seu HTML

    public DashboardPage(WebDriver driver){ this.driver = driver; }
    public void open(String baseUrl){ driver.get(baseUrl + "/dashboard"); }

    public boolean existeTextoOcupado(){
        return driver.getPageSource().contains("Ocupado") || !driver.findElements(vagaStatus).isEmpty();
    }
}
