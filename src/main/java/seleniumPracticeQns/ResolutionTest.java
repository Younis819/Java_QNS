package seleniumPracticeQns;

import java.time.Duration;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResolutionTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver =new ChromeDriver();
		int[][] resolutions = {
	            {1920, 1080}, 
	            {1366, 768},  
	            {768, 1024},  
	            {375, 667}    
	        };
		
		for(int[] res:resolutions)
		{
			driver.manage().window().setSize(new Dimension(res[0],res[1]));
			driver.get("https://demo.nopcommerce.com/register");
			Thread.sleep(3000);
		}
		

	}

}
