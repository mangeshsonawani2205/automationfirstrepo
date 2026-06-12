package utility;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;

public class SeleniumUtil {
	public static WebDriver driver;
	public static Properties prop;
	
	public WebDriver setUp(String browsername,String url){
		
		// TODO Auto-generated method stub
		if(browsername.equalsIgnoreCase("chrome")) {
			driver=new ChromeDriver();
		}else if(browsername.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
		}
		
		driver.manage().window().maximize();
		
		//implicit wait.
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get(url);
		
		return driver;
		
	}
		public Properties getPropsInstance(String propPath) {
			FileInputStream fis;
				try{
				fis= new FileInputStream(propPath);
				prop=new Properties();
				prop.load(fis);
			}catch(IOException e) {
				e.printStackTrace();
			}
			return prop;	
		}
}
