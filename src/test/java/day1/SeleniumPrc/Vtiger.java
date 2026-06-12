package day1.SeleniumPrc;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class Vtiger {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		
		//get url.
		driver.get("https://www.vtiger.com/");
		
		//get application title.
		String Title=driver.getTitle();
		System.out.println(Title);
		
		//get application url.
		String Url=driver.getCurrentUrl();
		System.out.println(Url);
		
		driver.close();

	}

}
