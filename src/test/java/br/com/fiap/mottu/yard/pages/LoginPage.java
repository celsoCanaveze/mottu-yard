package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;
    private By btnLoginGithub = By.cssSelector("a[href*='/oauth2/authorization/github']"); // link padrão
    public LoginPage(WebDriver driver){ this.driver = driver; }

    public void open(String baseUrl){
        driver.get(baseUrl + "/login");
    }

    public void clickLoginWithGithub(){
        driver.findElement(btnLoginGithub).click();
    }
}
