package soucedemo.Home;

import core.BaseTest;
import core.DriverManager;
import org.example.saucedemo.HomePage;
import org.example.saucedemo.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
public class HomePageTest extends BaseTest {

    @Test(groups = {"smoke"} )
    public void verifyHomePage() {
        WebDriver driver = DriverManager.getDriver();
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);

        loginPage.login("standard_user", "secret_sauce");
        homePage.verifyHomePage();
    }

}


