package day7.SeleniumPrc;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utility.SeleniumUtil;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//lecture 49 repeate with practice.
public class PropertyFile {

	public static void main(String[] args)throws IOException {
		//lecture 49 /43min.
		//load property file to read test data for script.
		
		
		SeleniumUtil getInstance=new SeleniumUtil();
		Properties prop=getInstance.getPropsInstance(".\\src\\test\\resources\\testData\\AppData.properties");
		
		WebDriver driver=getInstance.setUp(prop.getProperty("browsername"), prop.getProperty("url"));
		
		
		driver.findElement(By.id("user-name")).sendKeys(prop.getProperty("user-name"));
		
		driver.findElement(By.id("password")).sendKeys(prop.getProperty("password"));
		
		driver.findElement(By.id("login-button")).click();
		
		String expectedTitle=prop.getProperty("expectedTitle");
		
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
