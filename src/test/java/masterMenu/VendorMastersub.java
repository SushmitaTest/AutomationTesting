package masterMenu;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class VendorMastersub extends vendormaster {

	By menuMobule= By.xpath("//span[text()='Master Menu']");
	By vendoreMod1 =By.xpath("//span[text()='Vendor Master']");
	By vname1  =By.xpath("//input[@id='ctl00_ContentPlaceHolder2_txtVendorN']");
	By vemailvemail1=By.xpath("//input[@id='ctl00_ContentPlaceHolder2_email']");
	By vcode1=By.xpath("//input[@id='ctl00_ContentPlaceHolder2_txtVendorCode']");
	By vMob1=By.xpath("//input[@id='ctl00_ContentPlaceHolder2_txtMobileNo']");
	By city1=By.xpath("//input[@id='ctl00_ContentPlaceHolder2_txtCity']");
	By compName1=By.xpath("//input[@id='ctl00_ContentPlaceHolder2_txtCompanyName']");
	By Vendaddr1=By.xpath("//textarea[@tabindex='7']");
	By chbox1=By.xpath("//input[@id='ctl00_ContentPlaceHolder2_chkActive']");
	By savebtn1=By.xpath("//input[@id='ctl00_ContentPlaceHolder2_btnSave']");
	By clearbtn1=By.xpath("//input[@ID='ctl00_ContentPlaceHolder2_btnClear']");
	
	
	
	public void master() throws InterruptedException 
	{
		
				WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(30));
				 wait1.until(ExpectedConditions.visibilityOfElementLocated(menuMobule)).click();

				Thread.sleep(3000);
				WebDriverWait wait2= new WebDriverWait(driver, Duration.ofSeconds(30));
			    wait2.until(ExpectedConditions.visibilityOfElementLocated(vendoreMod1)).click();		
		
				Thread.sleep(3000);
				WebDriverWait wait3= new WebDriverWait(driver, Duration.ofSeconds(30));
				wait3.until(ExpectedConditions.visibilityOfElementLocated(vname1)).sendKeys("infotechreturn");	
				
				Thread.sleep(3000);
				WebDriverWait wait4= new WebDriverWait(driver, Duration.ofSeconds(30));
				 wait4.until(ExpectedConditions.visibilityOfElementLocated(vemailvemail1)).sendKeys("info@gamil.com");	
							
				Thread.sleep(3000);
				WebDriverWait wait41= new WebDriverWait(driver, Duration.ofSeconds(30));
				 wait41.until(ExpectedConditions.visibilityOfElementLocated(vcode1)).sendKeys("VVC002");	
							
				Thread.sleep(3000);
				WebDriverWait wait5= new WebDriverWait(driver, Duration.ofSeconds(30));
				 wait5.until(ExpectedConditions.visibilityOfElementLocated(vMob1)).sendKeys("9090898990");	
							
				Thread.sleep(3000);
				WebDriverWait wait6= new WebDriverWait(driver, Duration.ofSeconds(30));
				wait6.until(ExpectedConditions.visibilityOfElementLocated(city1)).sendKeys("nashik");
				
				Thread.sleep(3000);
				WebDriverWait wait7= new WebDriverWait(driver, Duration.ofSeconds(30));
			    wait7.until(ExpectedConditions.visibilityOfElementLocated(compName1)).sendKeys("ReturnCom");		
				
				Thread.sleep(3000);
				 WebDriverWait wait8= new WebDriverWait(driver, Duration.ofSeconds(30));
				 wait8.until(ExpectedConditions.visibilityOfElementLocated(Vendaddr1)).sendKeys("ReturnCom");	
				
				Thread.sleep(3000);
			     wait8.until(ExpectedConditions.visibilityOfElementLocated(chbox1)).click();
				
			    Thread.sleep(5000);
			    wait8.until(ExpectedConditions.visibilityOfElementLocated(savebtn1)).click();
			    Thread.sleep(5000);
			    wait8.until(ExpectedConditions.visibilityOfElementLocated(clearbtn1)).click();
				 
				 
				 
				 
				 
				 
			
			    
			    
		
	}
	
	
}
