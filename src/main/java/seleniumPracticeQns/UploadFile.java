package seleniumPracticeQns;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadFile {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");	
		
		driver.findElement(By.xpath("//input[@id='singleFileInput']")).sendKeys("C:\\MyAutomation\\Projects\\Test_Automation\\src\\main\\resources\\Trick.txt");
         
		Thread.sleep(4000);
	}

}
