package day7.SeleniumPrc;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropdownList {

	public static void main(String[] args) {
		// Lecture 49.
		// Handling Dropdown script.
		// custom dropdown. https://www.w3schools.com/bootstrap/bootstrap_dropdowns.asp
		// standard dropdown. when use the select html tag.
		
		WebDriver driver=new ChromeDriver();
		
		//to maximize the browser window use.
		driver.manage().window().maximize();
		
		// implicite wait.
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://demo.automationtesting.in/Register.html");
		
		//identify the required dropdown list.
		WebElement dropdown=driver.findElement(By.id("Skills"));
		
		//Create an instance of select class and pass identified dropdown instance to its constructor.
		Select select=new Select(dropdown);
		
		//you can perform any required operation on dropdown using select class instance.
		System.out.println("Is my dropdown allows multiple selection ? "+select.isMultiple());
		
		System.out.println("by Default option selected in dropdown is: "+select.getFirstSelectedOption().getText());
		
		System.out.println("option count in dropdown : "+select.getOptions().size());
		
		select.selectByIndex(2);
		
		System.out.println("Selected option from index 2: "+select.getFirstSelectedOption().getText());
		
		select.selectByValue("APIs");
		System.out.println("Selected option using values as 'APIs' : "+select.getFirstSelectedOption().getText());
		
		select.selectByVisibleText("Backup Management");
		System.out.println("Selected option using, visible text as 'Backup Management' : "+select.getFirstSelectedOption().getText());

	}

}
