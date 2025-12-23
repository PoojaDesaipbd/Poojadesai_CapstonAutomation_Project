package final_package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Class_1 extends LaunchFinal 
{
	
	
    @BeforeMethod
    
		  
    @Test
    public void scr1()
    {

		 //to check wether textbox is visible and clickable 
		 WebElement textbox =driver.findElement(By.xpath("//*[@id='number']"));
		 System.out.println(textbox.isDisplayed());
		 System.out.println(textbox.isEnabled());
    }
    
    @Test
    public void scr2()
    {
    	 //to check wether caculate button is visible and clickable
		 WebElement calculatebutton=driver.findElement(By.xpath("//*[text()='Calculate!']"));
		 System.out.println(calculatebutton.isDisplayed());
		 System.out.println(calculatebutton.isEnabled());
		 
		 
    }
		@Test
		public void src3()
		{
		 //to check wether about is visible and clickable
			
		 WebElement about=driver.findElement(By.xpath("//*[text()='About']"));
		 System.out.println(about.isDisplayed());
		 System.out.println(about.isEnabled());
		 
		 
		}

		@Test
		public void scr4()
		{
		  //to check wether terms and conditions is visible and clickable
		 WebElement termsandconditions=driver.findElement(By.xpath("//*[text()='Terms and Conditions']"));
		 System.out.println(termsandconditions.isDisplayed());
		 System.out.println(termsandconditions.isEnabled());
		 
		}
		
		@Test
		public void scr5()
		{
			//to check wether privacy is visible and clickable
		    WebElement pvc=driver.findElement(By.xpath("//*[text()='Privacy']"));
		   System.out.println(pvc.isDisplayed());
		   System.out.println(pvc.isEnabled());
		}

		 
		 
		  
		
	

}


