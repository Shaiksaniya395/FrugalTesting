
package com.frugaltesting.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    By checkoutButton = By.id("checkout");
    By firstName = By.id("first-name");
    By lastName = By.id("last-name");
    By postalCode = By.id("postal-code");
    By continueButton = By.id("continue");
    By finishButton = By.id("finish");
    By successMessage = By.className("complete-header");

    By itemTotal = By.className("summary_subtotal_label");
    By taxAmount = By.className("summary_tax_label");
    By totalAmount = By.className("summary_total_label");

    By errorMessage = By.cssSelector("[data-test='error']");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickCheckout() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton))
            .click();

        wait.until(ExpectedConditions.urlContains("checkout-step-one"));
    }

    public void enterDetails(String first, String last, String zip) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName))
            .sendKeys(first);

        wait.until(ExpectedConditions.visibilityOfElementLocated(lastName))
            .sendKeys(last);

        wait.until(ExpectedConditions.visibilityOfElementLocated(postalCode))
            .sendKeys(zip);
    }

    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton))
            .click();
    }

    public String getItemTotal() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(itemTotal))
                   .getText();
    }

    public String getTaxAmount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(taxAmount))
                   .getText();
    }

    public String getTotalAmount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(totalAmount))
                   .getText();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage))
                   .getText();
    }

    public void clickFinish() {
        wait.until(ExpectedConditions.elementToBeClickable(finishButton))
            .click();
    }

    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage))
                   .getText();
    }
}
