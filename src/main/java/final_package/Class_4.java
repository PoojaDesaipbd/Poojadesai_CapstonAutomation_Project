package final_package;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Class_4 extends LaunchFinal 
{
    
    @Test
    public void tsr1()
    {
		//Click on the About link 
		driver.findElement(By.xpath("//*[text()='About']")).click();
		
        // 2. Wait until URL contains "about" to ensure page loads
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.urlContains("/about"));

        // 3. Now find all <a> tag elements
        List<WebElement> links = driver.findElements(By.tagName("a"));

        // 4. Print total count
        System.out.println("Total links on About page: " + links.size());
 
        //linkname
        for (int i = 0; i < links.size(); i++) {
            WebElement link = links.get(i);
            System.out.println(link.getText() + " → URL: " + link.getAttribute("href"));
        
        }

        // 6. Assertion: check that count > 5
        Assert.assertTrue(links.size() > 5, 
            "links present are: " + links.size());
		
	}

}
