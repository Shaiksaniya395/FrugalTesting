package com.frugaltesting.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.ITestContext;

import com.frugaltesting.pages.LoginPage;
import com.frugaltesting.pages.ProductsPage;
import com.frugaltesting.pages.CheckoutPage;
import com.frugaltesting.listeners.ScreenshotListener;

@Listeners(ScreenshotListener.class)
public class LoginTest {

    WebDriver driver;
    LoginPage loginPage;

    @BeforeMethod
    public void setUp(ITestContext context) {
        driver = new ChromeDriver();
        context.setAttribute("driver", driver);

        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
    }

    @Test
    public void validLoginTest() {
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));

        Assert.assertEquals(
            driver.findElement(By.className("title")).getText(),
            "Products"
        );
    }

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][] {
            {
                "locked_out_user",
                "secret_sauce",
                "Epic sadface: Sorry, this user has been locked out."
            },
            {
                "standard_user",
                "wrong_password",
                "Epic sadface: Username and password do not match any user in this service"
            }
        };
    }

    @Test(dataProvider = "loginData")
    public void negativeLoginTest(
            String username, String password, String expectedError) {

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

        Assert.assertEquals(
            loginPage.getErrorMessage(),
            expectedError
        );
    }

    @Test
    public void addToCartTest() {
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.addFirstProductToCart();
        productsPage.addSecondProductToCart();

        Assert.assertEquals(productsPage.getCartCount(), "2");

        productsPage.openCart();

        Assert.assertEquals(
            driver.findElements(By.className("inventory_item_name")).size(), 2
        );

        Assert.assertEquals(
            driver.findElements(By.className("inventory_item_price")).size(), 2
        );

        Assert.assertEquals(
            driver.findElements(By.className("inventory_item_name"))
                  .get(0).getText(),
            "Sauce Labs Backpack"
        );

        Assert.assertEquals(
            driver.findElements(By.className("inventory_item_name"))
                  .get(1).getText(),
            "Sauce Labs Bike Light"
        );
    }

    @Test
    public void checkoutTest() {
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.addFirstProductToCart();
        productsPage.addSecondProductToCart();
        productsPage.openCart();

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.clickCheckout();
        checkoutPage.enterDetails("Saniya", "Shaik", "515001");
        checkoutPage.clickContinue();

        double item = Double.parseDouble(
            checkoutPage.getItemTotal().replace("Item total: $", "")
        );

        double tax = Double.parseDouble(
            checkoutPage.getTaxAmount().replace("Tax: $", "")
        );

        double total = Double.parseDouble(
            checkoutPage.getTotalAmount().replace("Total: $", "")
        );

        Assert.assertEquals(total, item + tax, 0.01);

        checkoutPage.clickFinish();

        Assert.assertEquals(
            checkoutPage.getSuccessMessage(),
            "Thank you for your order!"
        );
    }

    @Test
    public void emptyFirstNameCheckoutTest() {
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.addFirstProductToCart();
        productsPage.openCart();

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.clickCheckout();
        checkoutPage.enterDetails("", "Shaik", "515001");
        checkoutPage.clickContinue();

        Assert.assertEquals(
            checkoutPage.getErrorMessage(),
            "Error: First Name is required"
        );
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
