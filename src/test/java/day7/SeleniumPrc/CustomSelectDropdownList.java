package day7.SeleniumPrc;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CustomSelectDropdownList {

	public static void main(String[] args) {
		//custom dropdown list use here.lecture 49.
		WebDriver driver=new ChromeDriver();
		
		//to maximize the browser window.
		driver.manage().window().maximize();
		
		//implicite wait.
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://www.w3schools.com/bootstrap/bootstrap_dropdowns.asp");
		
		driver.findElement(By.cssSelector("#menu1")).click();
		
		List<WebElement> dropDownList=driver.findElements(By.cssSelector("ul[aria-labelledby=\"menu1\"]>li"));
		
		System.out.println("Dropdown List count is: "+dropDownList.size());
		
		for(WebElement element:dropDownList) {
			System.out.println(element.getText());
		}
		
		dropDownList.get(2).click();
		//when revise then try with the selenium util lecture 49 37min.
		//must to practice that.
	}

}
