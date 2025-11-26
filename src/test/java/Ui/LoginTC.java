package Ui;

import Utilities.JsonReader;
import Utilities.Logs;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AddItemToTheCart;
import pages.LoginPage;

import java.util.logging.Logger;

public class LoginTC extends Base {

    @Test
    public void validLogin(){
        String username = JsonReader.getJsonData("Logindata","UserName");
        String password =JsonReader.getJsonData("Logindata","Password");
        String expectedUrl =JsonReader.getJsonData("Logindata","expected url");

        Logs.info("starting valid login ");
        LoginPage login =new LoginPage(driver);
        Logs.info("entering valid username: "+username);
        login.enterUsername(username);
        Logs.info("entering valid password ");
        login.enterPassword(password);
        Logs.info("clicking login btn ");
       AddItemToTheCart addItemToTheCart = login.clickLogin();
       Logs.info("assert navigate add to item page:" +expectedUrl);
        Assert.assertEquals(driver.getCurrentUrl(),expectedUrl,"fail");
        Logs.info("test case passed");

    }






}
