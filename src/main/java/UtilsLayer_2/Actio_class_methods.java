package UtilsLayer_2;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import BaseLayer.Baseclass;

public class Actio_class_methods extends Baseclass {

	
	
	
	
	public static void clickOnElement(WebElement wb)                                 // overloading   1           overrding 2 - see pageLayer package
	{
		Actions act = new Actions(driver);
		
		act.click(wb).build().perform();
		
		
		
	}
	
	public static void clickOnElement(WebElement wb,String element_name)           // overloading   1
	{
		Actions act = new Actions(driver);
		
		act.click(wb).build().perform();
		
		System.out.println( "click on the element " + element_name );
		
		
		
	}
	
	
	
}
