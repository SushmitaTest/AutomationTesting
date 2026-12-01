package lOGIN;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginCredentials  {
	private WebDriver driver;
	 private WebDriverWait wait;
	
	
		By username1 =By.id("txtUserName1") ;
		By password1=By.id("txtPassword1");
		By click1 =By.id("btnLogin");
				
	
		public LoginCredentials(WebDriver driver)
		{
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	    }
		
		
		
		public void login(String username,String password ) throws InterruptedException
		{
			  wait.until(ExpectedConditions.visibilityOfElementLocated(username1)).sendKeys(username);
			  Thread.sleep(3000);
			  wait.until(ExpectedConditions.elementToBeClickable(password1)).sendKeys(password);
			  Thread.sleep(3000);
			  wait.until(ExpectedConditions.elementToBeClickable(click1)).click();
			    
			 
		}
		
		
		
		
		
		
		
		
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
