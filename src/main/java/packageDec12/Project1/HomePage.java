package packageDec12.Project1;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	    
	      WebDriver driver;
	    @FindBy(xpath="//span[@class='nav-line-2 ']")
	     private	WebElement  accountslist;
	    
	    @FindBy(xpath="//span[text()='Sign in']")
	       private WebElement Signin;
	    
	    @FindBy(id="twotabsearchtextbox")
	    
	    private  WebElement SearchProduct;
	    
	    
	 public void hoveroverOnaccountList(WebDriver driver) throws InterruptedException
	 {
		 Actions a= new Actions(driver);
		 a.moveToElement(accountslist).perform();
		 Thread.sleep(3000);
	 }
	    
	 public void SignIn(WebDriver driver) throws InterruptedException
	 {
		 Signin.click();
	 }
	 
	 public void Search(WebDriver driver)
	 {
		 SearchProduct.sendKeys("shoes" + Keys.ENTER);
	 }
	 

	  
	    public HomePage(WebDriver driver)
	    {
	    	PageFactory.initElements(driver, this);
	    	
	    	//this keyword assign the local variable to global
	    }

}
