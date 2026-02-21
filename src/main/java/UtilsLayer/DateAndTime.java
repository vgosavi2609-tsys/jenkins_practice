package UtilsLayer;

import java.text.SimpleDateFormat;
import java.util.Date;

import BaseLayer.Baseclass;

public class DateAndTime extends Baseclass {

	
	public static String year()
	{
		
		SimpleDateFormat simple = new SimpleDateFormat("yyyy");
		
		Date date=new Date();
		
		String yr=simple.format(date);
		return yr;
	}
	
	public static String monthYear()
	{
		SimpleDateFormat simple=new SimpleDateFormat("MMMyyyy");
		
		String my=simple.format(new Date());
		
		return my;
	}
	
	public static String date()
	{
		
		return new SimpleDateFormat("ddMMMyyyy").format(new Date());
		
	}
	
	public static String dateTime()
	{
		
		
		return new SimpleDateFormat("ddMMMyyyy HHmmss").format(new Date());
		
		
	}
	
	
	
}
