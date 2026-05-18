package com.practice.automationLatest2026.selenium_practice;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Login_and_VerifyDashboard {

    WebDriver driver;

    public void setup() {
        WebDriverManager.edgedriver().setup(); // Auto manages driver
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.get("https://demo.guru99.com/V4/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public void login(String username, String password) {
        // Enter ACTUAL parameters (not hardcoded strings)
        driver.findElement(By.name("uid")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.xpath("//input[@value='LOGIN']")).click();

        // Wait for dashboard + CORRECT assertion
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String actualText = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//td[text()='Manger Id : " + username + "']"))).getText();
        
        Assert.assertEquals(actualText.trim(), "Manger Id : " + username);
        System.out.println("Login Successful! Dashboard verified.");
    }

    public void screenshot() throws IOException {
        TakesScreenshot sh = (TakesScreenshot) driver;
        File f1 = sh.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(f1, new File("D:\\selenium-practice\\Screenshot.png"));
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public static void main(String[] args) throws IOException {
        Login_and_VerifyDashboard obj = new Login_and_VerifyDashboard();
        try {
            obj.setup();
            obj.login("mngr660854", "rEmArYn"); 
            obj.screenshot();
        } finally {
            obj.tearDown();
        }
    }
}