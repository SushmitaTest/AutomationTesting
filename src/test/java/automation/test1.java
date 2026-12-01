package automation;

import static org.testng.Assert.assertEquals;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.google.common.collect.Table.Cell;

public class test1 {
@Test(priority = 1)
	public void test() throws InterruptedException, EncryptedDocumentException, IOException
	{
		
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.justwravel.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
	
		String  window1 =driver.getWindowHandle();
		WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(30));
		
		try
		{
		WebElement santa=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='sear']")));
		santa.click();
		
		
		}
		catch(org.openqa.selenium.TimeoutException exception)
		{
			
			//System.out.println("skip the script");
			throw new SkipException("skipped");
			
			
			
			
		}
		Thread.sleep(3000);
		
		
		
		/*Thread.sleep(3000);
		FileInputStream fi =new FileInputStream("D:\\Sushmita.Workspace\\1TestProjects\\3.vts\\2.ALLFiles\\Test plan0.xlsx");
		Workbook wc=WorkbookFactory.create(fi);
		Sheet sheet =wc.getSheet("place");
		Row row =sheet.getRow(1);
		 org.apache.poi.ss.usermodel.Cell cell = row.getCell(0);

		String value=cell.getStringCellValue();
		wc.close();
		fi.close();
		
		Thread.sleep(3000);
		santa.sendKeys(value); */
	
		

	}
		
		
		

@Test(priority = 2)
	public void test2() 
	{
		
	boolean skipTest = true;
	if(skipTest)
    {
        throw new SkipException("Test case skipped");
    }
	      
	WebDriver driver =new ChromeDriver();
	driver.get("https://www.justwravel.com/");
		
	WebDriverWait wait1 =new WebDriverWait(driver,Duration.ofSeconds(30));
	WebElement santa=wait1.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='sear']")));
	santa.click();
	
	
	}
	
	
	
	
	
	
	
	
}