package day2.SeleniumPrc;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Example {

	public static void main(String[] args) {
	
		/**
		  TC2: verify login working or not for https://demo.vtiger.com/vtigercrm/index.php
		  open browser and enter application.
		  delete existing text and enter valid username.
		  delete existing text and enter valid password.
		  click on login button.
		  verigy home page is displayed or not.
		 */
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.vtiger.com/vtigercrm/index.php");
		
		WebElement usernameInputField=driver.findElement(By.id("username"));
		usernameInputField.clear();
		usernameInputField.sendKeys("admin");
	

		WebElement passwordInputField=driver.findElement(By.id("password"));
		passwordInputField.clear();
		passwordInputField.sendKeys("admin");
		
		WebElement signInButton=driver.findElement(By.className("buttonBlue"));
		signInButton.click();
		
		
		String expectedTitle="Dashboard";
		String actualTitle=driver.getTitle();
		
		System.out.println("Is login Successfull? : "+actualTitle.equals(expectedTitle));
	}

}
