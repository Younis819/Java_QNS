package day1;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.qafox.com/selenium/selenium-practice/");
		
		String parentwindow=driver.getWindowHandle();
		Set<String> allWindows=driver.getWindowHandles();
		
		//// Switch to child window
		for(String window:allWindows)
		{
			if(!window.equals(parentwindow))
			{
				driver.switchTo().window(window);
				driver.getTitle();
				driver.close();
			}
		}
		//switch back to parent window
		driver.switchTo().window(parentwindow);
        
	}

}
