package lOGIN;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.CopyUtils;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import dev.failsafe.internal.util.Durations;

public class Login {
	public WebDriver driver;
	public WebDriverWait wait;
	@Test
	
	public void login() throws InterruptedException, IOException
	{
		
      WebElement login = driver.findElement(By.xpath(""));
		
    JavascriptExecutor scroll =(JavascriptExecutor)driver;
    scroll.executeScript("arguments[0].scrollIntoView({block:'center'});",login);
     
     
    TakesScreenshot scrren =(TakesScreenshot)driver;
    File dir=new File("");
    
    File name =new File(dir,".png");
    File get= scrren.getScreenshotAs(OutputType.FILE);
    FileUtils.copyFile( get,name);
     
    
    String[][] name={
    	{},
    	{},
    	
    	
    };
    
    
    for(int i =0; i<name.length;i++)
    {
    WebElement login1 = driver.findElement(By.xpath(" name[i][0] "));
    
    }
    
    
    
    
    
    
    
    
    
    
    }
     
     
    
    
    
    
    
    
    
    
     
     
     
		
	}
	
	

}
