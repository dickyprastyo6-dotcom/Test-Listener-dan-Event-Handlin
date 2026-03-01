package soucedemo.Transaction;

import core.BaseTest;
import core.DriverManager;
import core.TestUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.saucedemo.HomePage;
import org.example.saucedemo.LoginPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import soucedemo.login.LoginTest;

public class TransactionTest extends BaseTest {


    private static final Logger log = LogManager.getLogger(LoginTest.class);



        @Test
        public void testCheckout() {

            // login dulu
            LoginPage login = new LoginPage(driver);
            login.login("standard_user", "secret_sauce");

            // tambah barang & masuk cart
             HomePage home = new HomePage(driver);
            home.addFirstProductToCart();
            home.goToCart();

            // checkout
            Transaction trx = new Transaction(driver);
            trx.checkout("Dicky", "Prastyo", "12345");

            // validasi
            Assert.assertTrue(trx.isCheckoutSuccessful());
        }
    }


