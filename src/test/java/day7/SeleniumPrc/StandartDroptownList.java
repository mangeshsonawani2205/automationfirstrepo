package day7.SeleniumPrc;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class StandartDroptownList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//https://omayo.blogspot.com/
		WebDriver driver=new ChromeDriver();
		
		//to maximize browser window use 
		driver.manage().window().maximize();
		
		//implicite wait.
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://omayo.blogspot.com/");
		
		//identify the required dropdown list.
		WebElement dropdown=driver.findElement(By.id("multiselect1"));
		
		//create an instance of select class and pass identified dropdown instance to its constructor.
		Select select=new Select(dropdown);
		
		//you can perform any required operation on dropdown using select class instance.
		System.out.println("Is my dropdown allow multiple selcetion? "+select.isMultiple());
		
		System.out.println("option count in dropdown: "+select.getOptions().size());
		
		select.selectByIndex(2);
		System.out.println("select option from index 2 :"+select.getFirstSelectedOption().getText());
		
	    select.selectByValue("swiftx");
		System.out.println("select option Using visible text as Swift : "+select.getFirstSelectedOption().getText());
		
		select.selectByVisibleText("Audi");
		System.out.println("slected option using text as Audi : "+select.getFirstSelectedOption().getText());
		
		System.out.println("Selected option count is: "+select.getAllSelectedOptions().size());
		
		select.deselectAll();

	}

}
