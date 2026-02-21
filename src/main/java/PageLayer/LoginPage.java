package PageLayer;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseLayer.Baseclass;
import UtilsLayer_2.WaitHelper;

public class LoginPage extends Baseclass {

	@FindBy(xpath="//button[@type='submit']")
	WebElement SUBMIT;
	
	
	public LoginPage()
	{
		PageFactory.initElements(driver,this);
	}
	
	public void validateLogin(String uname,String pass)
	{
		
		WebElement username=driver.findElement(By.name("username"));
		username.sendKeys(uname);
		
		WebElement password=driver.findElement(By.name("password"));
		password.sendKeys(pass);
		
		WaitHelper.elementToBeClickable(SUBMIT).click();
		
		
	}
	
	
}
