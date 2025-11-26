package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {


    private final WebDriver driver;
    private final By userNameField = By.id("user-name");
    private final By passwordField = By.id("password");
    private final By loginBtn = By.id("login-button");
    public LoginPage(WebDriver driver){
        this.driver=driver;
    }
    public  LoginPage enterUsername (String data){

    driver.findElement(userNameField).sendKeys(data);
      return this;
    }
    public  LoginPage enterPassword (String data){

        driver.findElement(passwordField).sendKeys(data);
        return this;

    }
    public  AddItemToTheCart clickLogin() {

        driver.findElement(loginBtn).click();
        return new AddItemToTheCart(driver);

    }



}
