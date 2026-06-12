package day4.SeleniumPrc;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CssSelector {


	public static void main(String[] args) {
		//lecture 46.45min
		// Css Selector.
		//5min.
		//https://www.saucedemo.com/
		//username :absolute path html>body>#root>div>div.login_wrapper>.login_wrapper-inner>div>div>form>div:first-child
		//username :relative path form>div:first-child
		
		WebDriver driver=new ChromeDriver();
		// To maximize browser window use. 
		driver.manage().window().maximize();
		//implicit wait.
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		
		driver.findElement(By.id("login-button")).click();
		
		String expectedTitle="Swag Labs";
		
		// explicit wait- webDriverwait.
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		
		// now you can implement required condition based on the need.
		wait.until(ExpectedConditions.titleIs(expectedTitle));
		
		String actualTitle=driver.getTitle();
		System.out.println("Actual Home Page Title: "+actualTitle);
		
		
		//that is the div id for the logout button-> way1 div>#react-burger-menu-btn
		// way2 button[id="react-burger-menu-btn"]
		//logout from the application.
		
		//logout from the application.
		driver.findElement(By.cssSelector("button[id=\"react-burger-menu-btn\"]")).click();
		
		driver.findElement(By.linkText("Logout")).click();
		
		
	}

}
