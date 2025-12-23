package final_package;

import java.io.FileInputStream;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import jxl.Sheet;
import jxl.Workbook;

public class LaunchFinal 
{
	
  public WebDriver driver;
   Sheet s;
   @BeforeMethod
   @Parameters("browser")
  
   public void launch(String namefbrowser) throws Exception
   {
	   
	       //Data Driven testing (4 to 10) find out the factorial and verify the result

	 		FileInputStream f = new FileInputStream("C:\\Users\\desai\\Desktop\\Bookprj.xls");
	 		Workbook wb = Workbook.getWorkbook(f);
	 		s = wb.getSheet("Sheet1");
	 		
	 		if(namefbrowser.equalsIgnoreCase("chrome")) {
	 		    driver = new ChromeDriver();
	 		}
	 		else if(namefbrowser.equalsIgnoreCase("firefox")) {
	 		    driver = new FirefoxDriver();
	 		}
	 		else {
	 		    throw new Exception("Invalid browser name");
	 		}
		
		driver.get("https://qainterview.pythonanywhere.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
   }
   
   @AfterMethod
   public void quit()
   {
	   driver.quit();
	   
   }
	

}
