package seleniumPracticeQns;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Links {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		//limiting the webDriver scope
		WebElement columnndriver=driver.findElement(By.xpath("//table[@class='gf-t']/tbody/tr/td[1]/ul"));
		int numOfLinks=columnndriver.findElements(By.tagName("a")).size();
		for(int i=1;i<numOfLinks;i++)
		{
			String clickonLinks=Keys.chord(Keys.CONTROL,Keys.ENTER);
			columnndriver.findElements(By.tagName("a")).get(i).sendKeys(clickonLinks);
			Thread.sleep(5000);
		}
		
	   Set<String> tabs= driver.getWindowHandles();
	   Iterator<String> it=tabs.iterator();
	   while(it.hasNext())
	   {
		   driver.switchTo().window(it.next());
		   System.out.println(driver.getTitle());
	   }
		
		
		
		
		
		
	}

}
