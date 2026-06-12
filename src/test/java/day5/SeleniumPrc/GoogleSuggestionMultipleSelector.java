package day5.SeleniumPrc;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utility.SeleniumUtil;

public class GoogleSuggestionMultipleSelector {

	public static void main(String[] args) {
		//lecture 47 36min.
		//get the google all serach element.
		SeleniumUtil getInstance=new SeleniumUtil();
		WebDriver driver=getInstance.setUp("chrome", "https://www.google.com");
		driver.findElement(By.name("q")).sendKeys("selenium");
		
		//identify google suggestions, count them and print one by one.
		
		//ul.G43f7e>li>div>div:nth-of-type(2)>div:nth-of-type(1)>div:nth-of-type(1)>span
		List <WebElement> suggetionList=driver.findElements(By.cssSelector("ul.G43f7e>li>div>div:nth-of-type(2)>div:nth-of-type(1)>div:nth-of-type(1)>span"));
		System.out.println("Number suggetion option: "+suggetionList.size());
		
		for(int i=0;i<suggetionList.size();i++) {
			suggetionList=driver.findElements(By.cssSelector("ul.G43f7e>li>div>div:nth-of-type(2)>div:nth-of-type(1)>div:nth-of-type(1)>span"));
			WebElement element=suggetionList.get(i);
			String name=element.getText();
			System.out.println("suggestion Menu Name: "+name);
		}
	}

}
