package com.frugaltesting.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {

    WebDriver driver;
    WebDriverWait wait;

    By firstAddToCartButton =
            By.id("add-to-cart-sauce-labs-backpack");

    By secondAddToCartButton =
            By.id("add-to-cart-sauce-labs-bike-light");

    By cartIcon = By.className("shopping_cart_link");
    By cartCount = By.className("shopping_cart_badge");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void addFirstProductToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(firstAddToCartButton))
            .click();
    }

    public void addSecondProductToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(secondAddToCartButton))
            .click();
    }

    public void openCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    public String getCartCount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartCount))
                   .getText();
    }
}
