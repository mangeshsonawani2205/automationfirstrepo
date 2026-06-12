package day3.SeleniumPrc;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LocatorAdvance {


	public static void main(String[] args) {
		//lecture 45.
		//Environment setup.
		//path selected of the eclicps workspace.
		
		//css attribute validation.
		//point class.
		//x and y coordinate.
		
		WebDriver driver=new ChromeDriver();
		//To maximize browser window use.
		driver.manage().window().maximize();
		
		//implicit wait.
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://demo.vtiger.com/vtigercrm/index.php");
		
		WebElement usernameInputField=driver.findElement(By.id("username"));
		usernameInputField.clear();
		
		WebElement passwordInputField=driver.findElement(By.id("password"));
		passwordInputField.clear();
		
		driver.findElement(By.className("buttonBlue")).click();
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		
		wait.until(ExpectedConditions.textToBe(By.className("failureMessage"),"Please enter valid username"));
		
		// to get coordinate of any element user getLocation() which will return point class object.
		// using point class object you can easily get x or y coordinates of any element.
		
		WebElement errorMsg=driver.findElement(By.className("failureMessage"));
		Point errorpt=errorMsg.getLocation();
		int error_x=errorpt.getX();
		int error_y=errorpt.getY();
		
		
		
		System.out.println("Error msg x cord is: "+error_x);
		System.out.println("Error msg y cord is: "+error_y);
		
		//WebElement usernameInputField=driver.findElement(By.id("username"));
		Point usernamePt=usernameInputField.getLocation();
		int UserName_x=usernamePt.getX();
		int UserName_y=usernamePt.getY();
		
		System.out.println("Username X cord is:  "+UserName_x);
		System.out.println("Username Y cord is:  "+UserName_y);

		System.out.println("Is error msg getting displayed above username input field? "+(error_y<UserName_y));
		
		
		// to check color or font-family or font-size.
		// we need to use getCssValue(String), in this method.
		// we need provide required css attribute name and basedon the name it will return css attribute value .
		
		
		System.out.println("error msg color code (in RGBA format): "+errorMsg.getCssValue("color"));
		System.out.println("error msg font size: "+ errorMsg.getCssValue("font-size"));
		System.out.println("error msg font size: "+ errorMsg.getCssValue("font-family"));
		
			
		
	}

}
