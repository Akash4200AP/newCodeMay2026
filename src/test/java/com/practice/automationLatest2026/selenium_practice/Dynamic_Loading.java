package com.practice.automationLatest2026.selenium_practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dynamic_Loading {

	WebDriver driver;

	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	public void dynamicLoadValidate() {

		driver.findElement(By.xpath("//button[text()='Start']")).click();
		WebElement tar = driver.findElement(By.xpath("//h4[text()='Hello World!']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(tar));
		System.out.println(tar.getText());
		
		Assert.assertEquals(tar.getText(), "Hello World!");
		System.out.println("Hello World Visible and validated Successfully");

	}
	
	public void tearDown()
	{
		
		driver.quit();
	}

	public static void main(String[] args) {
		Dynamic_Loading ob=new Dynamic_Loading();
		ob.setup();
		ob.dynamicLoadValidate();
		ob.tearDown();
	}

}
