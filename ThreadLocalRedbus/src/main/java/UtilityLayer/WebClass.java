package UtilityLayer;

import org.openqa.selenium.WebElement;

import BaseLayer.BaseClass;

public class WebClass extends BaseClass{

	public static void clickmethod(WebElement wb)
	{
		if(wb.isDisplayed()&& wb.isEnabled())
		{
			wb.click();
		}
	}
	
	
	
	public static void sendKeysmethod(WebElement wb, String value)
	{
		if(wb.isDisplayed()&& wb.isEnabled())
		{
			wb.sendKeys(value);
		}
	}
	
	
	
}
