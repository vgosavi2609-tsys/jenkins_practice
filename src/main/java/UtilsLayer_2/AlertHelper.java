package UtilsLayer_2;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import BaseLayer.Baseclass;

public class AlertHelper extends Baseclass {

	
//	public static Alert checkAlertPresent()
//	{
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
//		
//		return wait.until(ExpectedConditions.alertIsPresent());
//		
//	}
	
	public static void clickOnAccept()
	{
//		Alert alt=checkAlertPresent();
//		alt.accept();
		
		WaitHelper.alertIsPresent().accept();
		
	}
	
	public static void clickOndismiss()
	{
//		Alert alt=checkAlertPresent();
//		alt.accept();
		WaitHelper.alertIsPresent().accept();
		
	}
	
	public static void captureText()
	{
//		Alert alt=checkAlertPresent();
//		alt.getText();
		WaitHelper.alertIsPresent().accept();
	}
	
	public static void sendText(String value)
	{
//		Alert alt=checkAlertPresent();
//		alt.sendKeys(value);
		
		WaitHelper.alertIsPresent().sendKeys(value);
		
	}
	
	
	
	
	
}
