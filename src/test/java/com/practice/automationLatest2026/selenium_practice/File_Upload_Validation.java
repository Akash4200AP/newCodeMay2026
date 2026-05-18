package com.practice.automationLatest2026.selenium_practice;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class File_Upload_Validation {

	WebDriver driver;

	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://demoqa.com/upload-download");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	public void uploadFile() throws IOException {

		File file = new File("E:\\Text_upload.txt");
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys(file.getAbsolutePath());

		String uploadedFile = driver.findElement(By.id("uploadedFilePath")).getText();

		Assert.assertTrue(uploadedFile.contains("Text_upload.txt"), "File not uploaded: " + uploadedFile);
		System.out.println("File Uploaded Successfully");

	}

	public void tearDown() {
		driver.quit();

	}

	public static void main(String[] args) throws IOException {

		File_Upload_Validation obj2 = new File_Upload_Validation();
		obj2.setup();
		obj2.uploadFile();
		obj2.tearDown();
	}

}
