package Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseClass {
	
	
	public WebDriver driver;
	@Parameters("Browser")   
	@BeforeMethod
	public void launch(String nameOfBrowser) throws InterruptedException	
	{
		if(nameOfBrowser.equals("Chrome"))
		{		
		driver= new ChromeDriver();
		}
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.get("https://www.amazon.in/");
		Thread.sleep(5000);
	}
	@AfterMethod
	public void quit()
	{
		driver.quit();
	}

}
