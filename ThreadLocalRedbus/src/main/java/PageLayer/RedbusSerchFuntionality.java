package PageLayer;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

import BaseLayer.BaseClass;
import UtilityLayer.CalenderHandle;
import UtilityLayer.WebClass;

public class RedbusSerchFuntionality extends BaseClass{

//create object repository using pom with pageFactory
	
	@FindBy(id="src")
	WebElement fromcity;
	
	@FindBy(xpath="//ul[@class='sc-dnqmqq dZhbJF']/child::li[2]")
	WebElement ddfrom;
	
	@FindBy(id="dest")
	WebElement tocity;
	
	@FindBy(xpath="//ul[@class='sc-dnqmqq dZhbJF']/child::li[2]")
	WebElement ddto;
	
	@FindBy(id="onwardCal")
	WebElement calender;
	
	@FindBy(xpath="//div[@class='DayNavigator__IconBlock-qj8jdz-2 iZpveD'][2]")
	WebElement monthyear;

	@FindBy(xpath="//div[@class='DayNavigator__IconBlock-qj8jdz-2 iZpveD'][3]")
	WebElement nxtbutton;
	
	@FindBys(@FindBy(xpath="//div[@class='DayTiles__CalendarDaysBlock-sc-1xum02u-0 isgDNj']"))
	List<WebElement> dlist;
	
	@FindBy(id="search_button")
	WebElement serchbutton;
	
//ititialize object repositry
	
	public RedbusSerchFuntionality()
	{
		PageFactory.initElements(getdriver(),this);
	}
	
//create asscoiated non static methods fro eacha nd every repository
	
	public void serchfunctionalityredbus(String Fromcity,String Tocity,String Monthyear,String Date) throws InterruptedException
	{
		Thread.sleep(2000);
		
		WebClass.sendKeysmethod(fromcity, Fromcity);

		Thread.sleep(2000);
		
		WebClass.clickmethod(ddfrom);

		Thread.sleep(2000);
		
		WebClass.sendKeysmethod(tocity, Tocity);

		Thread.sleep(2000);
		
		WebClass.clickmethod(ddto);

		Thread.sleep(2000);
		
		WebClass.clickmethod(calender);

		Thread.sleep(2000);
		
		CalenderHandle.handlemonthandyear(monthyear,Monthyear,nxtbutton);

		Thread.sleep(2000);
		
		CalenderHandle.handleDate(dlist, Date);
		
	
	}





}
