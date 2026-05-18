package com.practice.automationLatest2026.selenium_practice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Form_Submission_with_Dropdown_Radio {

	WebDriver driver;

	public void setup() {
		WebDriverManager.edgedriver().setup(); // Auto manages driver
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://demoqa.com/automation-practice-form");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	public void formSubmission(String name, String lastname, String email) {

		driver.findElement(By.id("firstName")).sendKeys(name);
		driver.findElement(By.id("lastName")).sendKeys(lastname);
		driver.findElement(By.id("userEmail")).sendKeys(email);

		WebElement rightElement = driver.findElement(By.xpath("//label[text()='Male']"));
		WebElement targetElement = driver
				.findElement(RelativeLocator.with(By.xpath("//input[@type='radio']")).toLeftOf(rightElement));
		targetElement.click();

		driver.findElement(By.id("userNumber")).sendKeys("9022663377");

		WebElement dropdown = driver.findElement(By.id("dateOfBirthInput"));
		dropdown.click();

		Select sele1 = new Select(driver.findElement(By.className("react-datepicker__month-select")));
		sele1.selectByVisibleText("July");

		Select sele2 = new Select(driver.findElement(By.className("react-datepicker__year-select")));
		sele2.selectByVisibleText("1993");
		driver.findElement(By.xpath("//div[@aria-label='Month July, 1993']/div[4]/div[3]")).click();

		WebElement a = driver.findElement(By.xpath("//input[@role='combobox']"));
		a.sendKeys("English");
		a.sendKeys(Keys.ENTER);

		WebElement right = driver.findElement(By.xpath("//label[text()='Sports']"));
		WebElement targetlef = driver.findElement(RelativeLocator.with(By.id("hobbies-checkbox-1")).toLeftOf(right));
		targetlef.click();

		driver.findElement(By.xpath("//input[@type='file']")).sendKeys("E:\\uplodepic.jpeg");

//   JavascriptExecutor js=(JavascriptExecutor)driver;
//   js.executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.xpath("(//div[@class='css-1jqq78o-placeholder'])[1]")));
// 
//  List<WebElement> elem=driver.findElements(By.xpath("//div[@role='listbox']/div[starts-with(@id,'react-select-3-option')]"));
//   
//  for(WebElement allElement : elem)
//  {
//      if(allElement.getText().equals("NCR"))
//      {
//          allElement.click();
//          break;
//      }
//  }

		WebElement button = driver.findElement(By.id("submit"));

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", button);
		js.executeScript("arguments[0].click();", button);
		WebElement message = driver.findElement(By.xpath("//div[text()='Thanks for submitting the form']"));
		Assert.assertEquals(message.getText(), "Thanks for submitting the form");
		System.out.println("Form Submitted Sucussfully");
	}

	public void tearDown() {
		driver.quit();

	}

	public static void main(String[] args) {

		Form_Submission_with_Dropdown_Radio obj1 = new Form_Submission_with_Dropdown_Radio();
		obj1.setup();
		obj1.formSubmission("Sagar", "Patil", "sagar123@gmail.com");
		obj1.tearDown();
	}

}
