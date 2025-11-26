package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Checkout {
    private final WebDriver driver;
    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By zipCodeField = By.id("postal-code");
    private final By continueBtn = By.id("continue");
    private final By cancelBtn = By.id("cancel");
    public Checkout(WebDriver driver) {
        this.driver = driver;
    }

    public  Checkout enterFirstName (String data){

        driver.findElement(firstNameField).sendKeys(data);
        return this;

    }
    public Checkout enterLastName (String data){

        driver.findElement(lastNameField).sendKeys(data);
        return this;

    }
    public  Checkout enterZipCode (String data){

        driver.findElement(zipCodeField).sendKeys(data);
        return this;

    }
    public  CheckoutOverView clickContinue (){

        driver.findElement(continueBtn).click();
        return new CheckoutOverView (driver);

    }
    public  YourCart clickCancel (){

        driver.findElement(cancelBtn).click();
        return new YourCart(driver);

    }

}
