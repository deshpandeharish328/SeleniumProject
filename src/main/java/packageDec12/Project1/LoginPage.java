package packageDec12.Project1;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	    
	      WebDriver driver;
	    @FindBy(id="ap_email_login")
	     private WebElement username;
	    
	    @FindBy(id="continue")
	       private WebElement Continue;
	    
	    @FindBy(id="ap_password")
	       private WebElement Password;
	    
	    @FindBy(id="signInSubmit")
	       private WebElement  SigIn;
	    
	    
	    
	 public void enterUsername(WebDriver driver)
	 {
		 username.sendKeys("9908613085");
	 }
	    
	 public void ContinueButton(WebDriver driver)
	 {
		 Continue.click();;
	 }

	 public void enterPassword(WebDriver driver)
	 {
		 Password.sendKeys("MMHD@2402"); ;
	 }
	 public void ClickOnSignin(WebDriver driver) throws InterruptedException
	 {
		 SigIn.click();;
		 
		 Thread.sleep(15000);
	 }
	  
	 
	 
	    public LoginPage(WebDriver driver)
	    {
	    PageFactory.initElements(driver, this);
	    	
	    	//this keyword assign the local variable to global
	    }

}
