package org.example.saucedemo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.core.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Transaction extends BasePage{
    private static final Logger log = LogManager.getLogger(Transaction.class);
    @FindBy(id = "checkout")
    private WebElement checkoutbutton;

    @FindBy(id = "first-name")
    private WebElement firstnameInput;

    @FindBy(id ="last-name" )
    private WebElement lastnameInput;

    @FindBy(id = "postal-code")
    private  WebElement postalcodeInput;

    @FindBy(id = "continue")
    private WebElement continuebuton;

    @FindBy(id = "finish")
    private WebElement finishbutton;

    public Transaction(WebDriver driver) {
        super(driver);
        log.info("Transaction initialized");
    }

    public void Transaction(String firstname, String lastname, String postalcode) {
        log.info("Starting checkout process");

        checkoutbutton.click();
        log.info("contonue to payment");
        waitForElementToBeVisible(firstnameInput);

        firstnameInput.sendKeys(firstname);
        log.info("Firstname entered");
        lastnameInput.sendKeys(lastname);
        log.info("lastname entered");
        postalcodeInput.sendKeys(postalcode);
        log.info("postalcode entered");
        continuebuton.click();
        log.info("continue button clik page displayed detail payment");
        finishbutton.click();
        log.info("click finish button to clear payment");

    }
    public boolean isCheckoutSuccessful() {
        log.info("Checking if checkout is successful");
        try {
            waitForElementToBeVisible(completeHeader);
            boolean isSuccess = completeHeader.isDisplayed() &&
                    completeHeader.getText().equals("Thank you for your order!");

            if (isSuccess) {
                log.info("Checkout completed successfully");
            } else {
                log.warn("Checkout failed - success message not displayed");
            }

            return isSuccess;
        } catch (Exception e) {
            log.error("Checkout succes message not displayed: {}", e.getMessage());
            return false;
        }
    }

    public boolean isErrorMessageDisplayed() {
        log.info("Checking if error message is displayed");
        try {
            waitForElementToBeVisible(errorMessage);
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            log.info("No error message found");
            return false;
        }
    }

}

