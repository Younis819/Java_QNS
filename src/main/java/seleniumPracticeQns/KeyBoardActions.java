package seleniumPracticeQns;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardActions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
	//	driver.manage().window().setSize(new Dimension(1020,840));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.nopcommerce.com/register");
		
		//Actions act=new Actions();
	//	String newTab = Keys.chord(Keys.CONTROL, "t");

		// Open first new tab
	//	driver.findElement(By.tagName("body")).sendKeys(newTab);

		// Open second new tab
	//	driver.findElement(By.tagName("body")).sendKeys(newTab);
		
		
	//	driver.switchTo().newWindow(WindowType.TAB);
	//	driver.switchTo().newWindow(WindowType.TAB);
		
		
		
	}

}
