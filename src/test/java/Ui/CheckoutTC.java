package Ui;

import Utilities.Logs;
import org.testng.Assert;
import pages.Checkout;

public class CheckoutTC extends Base{
    public void ShouldContinueCheckout(){
        Checkout checkout=new Checkout(driver);
        Logs.info("Enter first name");

        checkout.enterFirstName("hoda");
        Logs.info("Enter last name");

        checkout.enterLastName("mohamed");
        Logs.info("Enter Zib code");

        checkout.enterZipCode("524326");
        checkout.clickContinue();
        Logs.info("assert navigate to overviewpage");

        Assert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/checkout-step-two.html");
        Logs.info("TC pass");

    }
    public void ShouldCancelCheckout() {
        Checkout checkout = new Checkout(driver);
        Logs.info("Enter first name");
        checkout.enterFirstName("hoda");
        Logs.info("Enter last name");
        checkout.enterLastName("mohamed");
        Logs.info("Enter Zib code");
        checkout.enterZipCode("524326");
        checkout.clickCancel();
        Logs.info("assert navigate to cart page");
        Assert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/cart.html");
        Logs.info("TC pass");
    }
}
