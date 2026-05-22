package UtilityLayer;

import java.util.List;

import org.openqa.selenium.WebElement;

import BaseLayer.BaseClass;

public class CalenderHandle extends BaseClass{

	public static void handlemonthandyear(WebElement wb,String value,WebElement nxtbutton)
	{
		while(true)
		{
			String month=wb.getText();
		
			System.out.println(month);
			
			if(month.contains(value))
			{
				break;
			}
			else
			{
				WebClass.clickmethod(nxtbutton);
			}
		}
	
		
	}
	
	public static void handleDate(List<WebElement> dlist,String value)
	{
		for(WebElement dd:dlist)
		{
			String dates=dd.getText();
			
			if(dates.contains(value))
			{
				WebClass.clickmethod(dd);
				break;
			}
		}
	}
	
	
	
}
