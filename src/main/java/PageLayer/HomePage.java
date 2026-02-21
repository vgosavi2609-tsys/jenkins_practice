package PageLayer;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseLayer.Baseclass;

public class HomePage extends Baseclass{

	
	@FindBy(xpath="//img[@alt='client brand banner']")
	WebElement logo;
	
	
	public HomePage()
	{
		PageFactory.initElements(driver,this);
	}
	
	
	public void validateHomepageTitle()
	{
		
		String title=driver.getTitle();
		
		
		if (title.contains("HRM"))
		{
			System.out.println("we came on home page");
		}
		
		else
		{
			System.out.println("we are not on home page");
		}
	}
	
	public  void validateHomePageLogo()
	{
		
		
		
		boolean b=logo.isDisplayed();
		System.out.println(b);
	}
}
