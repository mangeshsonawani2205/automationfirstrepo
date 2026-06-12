package day5.SeleniumPrc;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utility.SeleniumUtil;

public class HandlingMultipleElement {

	public static void main(String[] args) {
	//Lecture 47 10min.
	//Handling Multiple Elements.
	//give the count in a tag.	
		SeleniumUtil getInstance=new SeleniumUtil();
		WebDriver driver=getInstance.setUp("chrome","https://www.google.com/?zx=1780134418355");
		
		//get number links present in the current web page.
		List<WebElement> allLinks=driver.findElements(By.tagName("a"));
		System.out.println("Link count:  "+allLinks.size());
		
		//get numbers of input field in the current web page.
		List<WebElement> inputFields=driver.findElements(By.tagName("input"));
		System.out.println("input count: "+inputFields.size());
		
		
	}
}
