package seleniumPracticeQns;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserHandles {
	public static WebDriver driver;
	
	public static void switchToBrowserHandle(String str)
	{
		Set<String> allwindows=driver.getWindowHandles();
		
		for(String handler:allwindows)
		{
			driver.switchTo().window(handler);
			if(driver.getTitle().equals(str))
			{
				break;
			}
			
		}
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.xpath("//button[normalize-space()='New Tab']")).click();
		
		switchToBrowserHandle("Automation Testing Practice");
		
		System.out.println(driver.getTitle());

	}

}
