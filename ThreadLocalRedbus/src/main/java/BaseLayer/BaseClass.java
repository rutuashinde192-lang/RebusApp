package BaseLayer;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;


public class BaseClass {
	
	static ThreadLocal<WebDriver> td=new ThreadLocal<WebDriver>();

	public static WebDriver getdriver()
	{
		return td.get();
	}

	public static void intialization(String browsername)
	{
		if(browsername.equals("chrome"))
		{
			WebDriver drvier= (WebDriver) new ChromeDriver();
			
			td.set(drvier);
		}
		else if(browsername.equals("edge"))
		{
			WebDriver driver = (WebDriver) new EdgeDriver();
			
			td.set(driver);
		}
		else if(browsername.equals("incognito"))
		{
			ChromeOptions otp=new ChromeOptions();
			
			otp.addArguments("--incognito");
			
			WebDriver driver=(WebDriver) new ChromeDriver(otp);
			
			td.set(driver);
		}
		else if(browsername.equals("headless"))
		{
			ChromeOptions otp=new ChromeOptions();
			
			otp.addArguments("--headless");
			
			WebDriver driver=(WebDriver) new ChromeDriver(otp);
			
			td.set(driver);
	}
		else
		{
			System.out.println("choose diffrent browser");
		}

		getdriver().manage().window().maximize();
		
		getdriver().manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
		
		getdriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		getdriver().manage().deleteAllCookies();
		
		getdriver().get("https://www.redbus.in/");
		
		
			
		
	
	
	
	
	
	
	}
	
}
