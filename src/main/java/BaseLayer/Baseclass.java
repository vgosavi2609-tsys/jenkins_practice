package BaseLayer;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Baseclass {

	protected static WebDriver driver;
	public static void initialize()
	{
		
	 driver=new ChromeDriver();
	
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().window().maximize();
	
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	
	
	}
	
	
	
	public static void main(String[] args) {
		
	}

}
