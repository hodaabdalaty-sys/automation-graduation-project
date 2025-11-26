package Ui;

import Utilities.JsonReader;
import Utilities.Logs;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AddItemToTheCart;
import pages.LoginPage;

public class AddItemToTheCartTC extends Base {
    @Test

    public void addItem (){
        LoginPage login =new LoginPage(driver);

        String username = JsonReader.getJsonData("Logindata","UserName");
        String password =JsonReader.getJsonData("Logindata","Password");
        login.enterUsername(username);
        login.enterPassword(password);
        login.clickLogin();
        AddItemToTheCart additem =new AddItemToTheCart(driver);
        Logs.info("add item to cart Tc");
        additem.shouldAddToCart();
        Logs.info("remove btn");
        boolean isRemoveButtonDisplayed = driver.findElement(By.id("remove-sauce-labs-backpack")).isDisplayed();
        Assert.assertTrue(isRemoveButtonDisplayed, "Item was not added to cart successfully");
         Logs.info("passed");
    }

    @Test
    public void removeItem (){

        String username = JsonReader.getJsonData("Logindata","UserName");
        String password =JsonReader.getJsonData("Logindata","Password");

        LoginPage login =new LoginPage(driver);
        login.enterUsername(username);
        login.enterPassword(password);
        login.clickLogin();
        AddItemToTheCart additem =new AddItemToTheCart(driver);
        Logs.info("add item to cart Tc");
        additem.shouldAddToCart();
        AddItemToTheCart removeitem =new AddItemToTheCart(driver);
        Logs.info("remove item from cart Tc");
       removeitem.shouldRemoveFromCart();
        Logs.info("add btn");
        boolean isaddButtonDisplayed = driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).isDisplayed();
        Assert.assertTrue(isaddButtonDisplayed, "Item wasnt removed from cart successfully");
        Logs.info("passed");
    }


}
