package org.example.saucedemo;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

    private static final Logger log = LogManager.getLogger(HomePage.class);
    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    private WebElement addtocartButton;

    @FindBy(xpath ="//a[@class='shopping_cart_link']")
    private  WebElement shopingcart;

    @FindBy(id = "remove-sauce-labs-backpack")
    private WebElement removeButton;

    public HomePage (WebDriver driver) {
        super(driver);
        log.info("HomePage initialized");
    }
    public void addtoCart () {
        log.info("add to cart");
        addtocartButton.click();
        shopingcart.click();
        removeButton.click();
    }

    public void verifyHomePage(){
        log.info("On HomePage");
        addtocartButton.isDisplayed();
        shopingcart.isDisplayed();
        addtocartButton.click();
        removeButton.click();
    }
}


