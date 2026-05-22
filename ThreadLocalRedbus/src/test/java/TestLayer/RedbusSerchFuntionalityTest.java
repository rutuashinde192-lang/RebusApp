package TestLayer;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import BaseLayer.BaseClass;
import PageLayer.RedbusSerchFuntionality;

public class RedbusSerchFuntionalityTest extends BaseClass{

	@Parameters({"Browsername"})
	@BeforeTest
	public void setup(String Browsername)
	{
		BaseClass.intialization(Browsername);
	}
	
	@Parameters({"From","To"})
	@Test(priority=1)
	public void redbussrchtesting(String Fromcity,String Tocity) throws InterruptedException
	{
		RedbusSerchFuntionality serch=new RedbusSerchFuntionality();
		
		serch.serchfunctionalityredbus(Fromcity, Tocity,"May 2025","15");
	}
	
	@AfterTest
	public void terminateBrowser()
	{
		getdriver().quit();
	}
	
	
	
	
}
