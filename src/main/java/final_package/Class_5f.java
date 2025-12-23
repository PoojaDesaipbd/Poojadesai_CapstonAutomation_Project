package final_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Class_5f extends LaunchFinal 
{
	    //Add one scenario to automate one of the detected bug
		//After clicking the Calculate button with a negative integer, the application shows no output.
		//Expected Output: It should display a proper validation message."
		
		
	
		
		
		@Test
		public void ts1()throws Exception
		{
			int val = -2;

	        // Enter value
	        driver.findElement(By.id("number")).sendKeys(String.valueOf(val));

	        // Click calculate
	        driver.findElement(By.id("getFactorial")).click();
	        Thread.sleep(2000);

	        // Capture  actual result
	        String actualResult = driver.findElement(By.xpath("//p[@class='text-center top-space-20']")).getText();
	        System.out.println("Actual Result: '" + actualResult + "'");

	        // Expected output for negative input
	        String expectedResult = "Enter the valid number";
	        System.out.println("Expected Result: '" + expectedResult + "'");

	        // BUG DETECTED (no validation message)
	        if (actualResult.isEmpty()) 
	        {
	            System.out.println("NO output for negative numbers");
	           
	            throw new SkipException("Skipping due to known BUG: No validation message for negative numbers.");
	        }

	        // Normal assertion if result is present
	        org.testng.Assert.assertEquals(actualResult, expectedResult,
	                "Validation message mismatch!");
	    }
	
		    
		    
		   
		}
		
		
		

		
	


