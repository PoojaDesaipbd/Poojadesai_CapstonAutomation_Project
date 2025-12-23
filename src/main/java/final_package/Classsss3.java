package final_package;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import jxl.Sheet;
import jxl.Workbook;

public class Classsss3 extends LaunchFinal 
{
	
	@BeforeMethod
	
	
	@Test
	public void test1() throws Exception
	{
		   int rc = s.getRows();
	       System.out.println("Total Rows: " +rc);

	        for (int i = 4; i<rc; i++) 
	        {
	            String input = s.getCell(0, i).getContents();
	            int num = Integer.parseInt(input);

	            
	            long factorial = 1;
	            for (int j = 1; j <= num; j++) 
	            {
	                factorial = factorial * j;
	            }

	           
	            driver.findElement(By.id("number")).clear();
	            driver.findElement(By.id("number")).sendKeys(String.valueOf(num));
	            driver.findElement(By.id("getFactorial")).click();

	            Thread.sleep(2000);
	            
		
	}
	
	        
	
}
	

	}
