package final_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Class_2 extends LaunchFinal 
{
    
	
	@BeforeMethod
	
	
	@Test
	public void senr1()
	{
		
		//Verify the Placeholder in Textbox is = 'Enter an integer'
		 String getval =driver.findElement(By.xpath("//*[@name='number']")).getAttribute("placeholder");
		 System.out.println(getval);
	}
	
	@Test
	public void senr2()
	{
		
		//Verify the Title of the page contains = 'Factorial'      
		System.out.println("The title of the page is:"+driver.getTitle());
	}
	@Test
	public void senr3()
	{
		
		
		//Verify the URL contains = 'https'
		System.out.println(" The Url of the page is:"+driver.getCurrentUrl());
	
		

	}
	

}
