package seleniumPracticeQns;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frame_demo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		WebElement frameele=driver.findElement(By.cssSelector("frame[src='frame_1.html']"));
		
		driver.switchTo().frame(frameele);
		
		driver.findElement(By.cssSelector("input[name='mytext1']")).sendKeys("Hello");
		Thread.sleep(4000);
		driver.navigate().refresh();
		
		Thread.sleep(4000);
		
		

	}

}
