package day5.SeleniumPrc;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utility.SeleniumUtil;

public class HandlingMultipleItem {

	public static void main(String[] args) {
		//lecture 47.
		// use the css selector and using that use the munu count...
		SeleniumUtil getInstance=new SeleniumUtil();
		
		WebDriver driver=getInstance.setUp("chrome","https://demo.automationtesting.in/Register.html");
		
		//Identify menu option in webpage.
		List<WebElement> menu=driver.findElements(By.cssSelector("ul.navbar-nav>li>a"));
		
		System.out.println("List Of Webelement are: "+menu.size());
		
		for(int i=0;i<menu.size();i++) {
			WebElement element=menu.get(i);
			String name=element.getText();
			System.out.println("Menu "+(i+1)+"is: "+name);
		}
		
		System.out.println("****************************************************************************");
		//click the menu one by one.
		
		for(int i=0;i<menu.size();i++) {
			menu=driver.findElements(By.cssSelector("ul.navbar-nav>li>a"));//resone to avoid still element exception.
			 WebElement element=menu.get(i);
			String name=element.getText();
			System.out.println("Clicking Menu on name: "+(i+1)+"is: "+name);
			element.click();
			System.out.println("Current page Title: "+driver.getTitle());
			driver.navigate().back();
		}
		
		
	}

}
