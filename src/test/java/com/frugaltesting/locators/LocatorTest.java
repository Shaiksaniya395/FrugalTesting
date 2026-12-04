package com.frugaltesting.locators;

import org.openqa.selenium.By;

public class LocatorTest {

    public static void main(String[] args) {

        // Password input locators
        By passwordCSS =
            By.cssSelector("input[name='pwd'][data-testid='password-input']");

        By passwordXPath =
            By.xpath("//input[@name='pwd' and @data-testid='password-input']");

        // Signup button locators
        By buttonCSS =
            By.cssSelector("button[data-testid='signup-btn']");

        By buttonXPath =
            By.xpath("//button[@data-testid='signup-btn']");

        // Error message locators
        By errorCSS =
            By.cssSelector("span.msg.msg--error[role='alert']");

        By errorXPath =
            By.xpath("//span[contains(@class,'msg--error') and @role='alert']");

        System.out.println("Password CSS: " + passwordCSS);
        System.out.println("Password XPath: " + passwordXPath);

        System.out.println("Button CSS: " + buttonCSS);
        System.out.println("Button XPath: " + buttonXPath);

        System.out.println("Error CSS: " + errorCSS);
        System.out.println("Error XPath: " + errorXPath);
    }
}
