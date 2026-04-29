package seleniumPracticeQns;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_Demo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement ele=driver.findElement(By.cssSelector("#alertBtn"));
		
		ele.click();
		Alert alt=driver.switchTo().alert();
		alt.dismiss();
		
		WebElement ele2=driver.findElement(By.cssSelector("#promptBtn"));
		ele2.click();
		alt.sendKeys("hello");
		alt.accept();
		
		Thread.sleep(3000);
		

	}

}
