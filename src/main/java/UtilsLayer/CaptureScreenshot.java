package UtilsLayer;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;


import BaseLayer.Baseclass;

public class CaptureScreenshot extends Baseclass {

	
	
	public static String screenshot(String foldername,String tcname)
	{
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		
		 File src =ts.getScreenshotAs(OutputType.FILE);
		 
		 String destpath =System.getProperty("user.dir") + "//ScreenShot//" +  DateAndTime.year()+ "//" + DateAndTime.monthYear() +"//" + DateAndTime.date() +"//" + foldername+ "//" +tcname+DateAndTime.dateTime()+ ".png";
		 
		 File dest=new File(destpath);
		try
		{
		FileUtils.copyFile(src,dest);
		}
		catch(Exception e)
		{
			
		}
		 return destpath;
		
		
	}
}
