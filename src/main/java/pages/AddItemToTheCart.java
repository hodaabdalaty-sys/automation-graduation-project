package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddItemToTheCart {
    private final WebDriver driver;
    private final By addProductToCart = By.id("add-to-cart-sauce-labs-backpack");
    private final By removeProductToCart  = By.id("remove-sauce-labs-backpack");
    private final By clickImage  = By.xpath("//img[@alt=\"Sauce Labs Backpack\"]");

    public AddItemToTheCart(WebDriver driver) {
        this.driver = driver;
    }
    public AddItemToTheCart  shouldAddToCart (){
        driver.findElement(addProductToCart).click();
        return this;
    }
    public AddItemToTheCart  shouldRemoveFromCart ()
    {
        driver.findElement(removeProductToCart).click();
        return this;
    }
    public AddItemToTheCart clickImage (){
        driver.findElement(clickImage).click();
        return this;
    }


}
