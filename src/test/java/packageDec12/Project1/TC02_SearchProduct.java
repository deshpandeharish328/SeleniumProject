package packageDec12.Project1;

import org.testng.annotations.Test;

import Utility.BaseClass;

public class TC02_SearchProduct extends BaseClass{
	
	@Test
	public void ValidCredentials() throws InterruptedException
	{
		HomePage Page= new  HomePage(driver);
		
		Page.hoveroverOnaccountList(driver);
		Page.SignIn(driver);
		
		LoginPage logging= new LoginPage(driver);
		logging.enterUsername(driver);
		logging.ContinueButton(driver);
		logging.enterPassword(driver);
		logging.ClickOnSignin(driver); 
		
		Page.Search(driver);
	}
	

}
