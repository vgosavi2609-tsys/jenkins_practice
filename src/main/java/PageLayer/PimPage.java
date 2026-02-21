package PageLayer;

import org.openqa.selenium.By;

import BaseLayer.Baseclass;

public class PimPage extends Baseclass {

	
	
	public void addEmplyeeOnPIMpage()
	{
		
		
		driver.findElement(By.xpath("//div[@class=\"oxd-sidepanel-body\"]/descendant::li[2]")).click();
	}
}
