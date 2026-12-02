
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

public class InvalidLogin {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new EdgeDriver();

        try {

            driver.manage().window().maximize();

            // Open SauceDemo
            driver.get("https://www.saucedemo.com/");

            WebDriverWait wait = new WebDriverWait(
                    driver, Duration.ofSeconds(15));

            // Enter invalid username
            driver.findElement(By.id("user-name"))
                    .sendKeys("wrong_user");

            // Enter invalid password
            driver.findElement(By.id("password"))
                    .sendKeys("wrong_password");

            // Click login
            driver.findElement(By.id("login-button")).click();

            // Wait for invalid login error
            WebElement error = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//*[contains(text(),'Epic sadface')]")
                    )
            );

            // Verify error
            if (error.isDisplayed()) {

                System.out.println("Invalid Login Test Passed!");

                System.out.println("Error Message: "
                        + error.getText());

                // Create screenshot folder
                Files.createDirectories(
                        Paths.get("Screenshots"));

                // Capture screenshot
                TakesScreenshot ts =
                        (TakesScreenshot) driver;

                File file =
                        ts.getScreenshotAs(OutputType.FILE);

                // Save screenshot
                Files.copy(
                        file.toPath(),
                        Paths.get("Screenshots/Image2.png"),
                        StandardCopyOption.REPLACE_EXISTING
                );

                System.out.println(
                        "Screenshot Captured Successfully!");
            }

        } finally {

            driver.quit();
        }
    }
}
