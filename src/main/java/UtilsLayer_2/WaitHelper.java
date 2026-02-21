package UtilsLayer_2;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import BaseLayer.Baseclass;

public class WaitHelper extends Baseclass {

	
	public static WebElement visibilityOf(WebElement wb)
	{
		 WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(30));
		 
		  return wait.until(ExpectedConditions.visibilityOf(wb));
		
	}
	
	public static List <WebElement> visibilityOfAllElements(List<WebElement> list)
	{
		 WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(30));
		 
		  return wait.until(ExpectedConditions.visibilityOfAllElements(list));
		
		
	}
	
	public static WebElement elementToBeClickable(WebElement wb)
	{
	 WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(30));
	 
	  return wait.until(ExpectedConditions.elementToBeClickable(wb));
	}
	
	
	public static Alert alertIsPresent()
	{
		WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(30));
		 
		  return wait.until(ExpectedConditions.alertIsPresent());
		
	}
	
	
	
		
	
	
	
}
