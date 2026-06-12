package day1.SeleniumPrc;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class BrowserDriver {

    public static void main(String[] args) {
        
        WebDriver driver = new ChromeDriver();
        
        //provide the url to the script
        driver.get("https://www.google.com");
        
        //get title from the script.
        String st = driver.getTitle();
        System.out.println(st);
        
        //get url from the script.
        String surl = driver.getCurrentUrl();
        System.out.println(surl);
        
        //get the page sourcecode and print the length.
        String scode = driver.getPageSource();
        System.out.println(scode.length());
        
        driver.close();
    }
}