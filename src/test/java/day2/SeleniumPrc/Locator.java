package day2.SeleniumPrc;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// TC1: Verify login working or not for https://www.saucedemo.com/
		// open browser and enter application url.
		// enter valid user name.
		// enter valid password.
		// click on login button.
		// verigy home page is displayed or not.
		
		//open required browser.
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		
		//Identigy username and password field.
		WebElement usernameInputField=driver.findElement(By.id("user-name"));
		usernameInputField.sendKeys("standard_user");
		
		WebElement passwordInputField=driver.findElement(By.id("password"));
		passwordInputField.sendKeys("secret_sauce");
		
		// identify login button.
		WebElement loginButton=driver.findElement(By.id("login-button"));
		
		// click on login button.
		loginButton.click();
		
		// validate home page.
		String expectedUrl="inventory";
		//String expectedUrl="inventory.html";
		
		String actualUrl=driver.getCurrentUrl();
		//System.out.println("Is login Successfull? : "+actualUrl.endWith(expectedUrl));
		System.out.println("Is login Successfull? : "+actualUrl.contains(expectedUrl));
		
		
	
		
	}

}
