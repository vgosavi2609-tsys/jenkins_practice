package UtilsLayer;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import BaseLayer.Baseclass;
import UtilsLayer_2.WaitHelper;


public class HandleDropdown extends Baseclass {

	
	public static void handleDropDownWithoutSelectTag(List<WebElement>ls,String Expectedvalue)
	{
	    
	for(WebElement abc:WaitHelper.visibilityOfAllElements(ls))
	{
		String allValues=abc.getText();
		
		if(Expectedvalue.equals(allValues))
		{
			abc.click();
			break;
		}
	}
	}
	
	public static void selectbyVisibileText(WebElement wb,String value)
	{
		
		    Select se=new Select(WaitHelper.visibilityOf(wb));
		    
		    se.selectByVisibleText(value);
		
	}
	
	
	
		
	
	
}
