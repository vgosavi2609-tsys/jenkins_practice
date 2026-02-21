package PageLayer;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseLayer.Baseclass;
import UtilsLayer_2.Actio_class_methods;


public class calling_Utils_methods_for_practice extends Baseclass {

	
	@FindBy(xpath="abc")
	WebElement clk;
	
	public calling_Utils_methods_for_practice()
	{
		PageFactory.initElements(driver,this);
	}
	public void clikele()
	{
		Actio_class_methods.clickOnElement(clk);                 // overrding 2  - see utilsLayer2 pkg
	}
	
	
	
}
