package com.frugaltesting.listeners;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ScreenshotListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        WebDriver driver = (WebDriver) result.getTestContext()
                .getAttribute("driver");

        if (driver != null) {
            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            File destination = new File(
                    "screenshots/" + result.getName() + ".png");

            try {
                destination.getParentFile().mkdirs();
                java.nio.file.Files.copy(
                        source.toPath(), destination.toPath(),
                        java.nio.file.StandardCopyOption.REPLACE_EXISTING);

                System.out.println("Screenshot saved: "
                        + destination.getAbsolutePath());

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}