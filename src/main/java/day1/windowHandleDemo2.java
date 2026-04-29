package day1;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowHandleDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//switch to any tab and perform any action like close the window
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.qafox.com/selenium/selenium-practice/");
		WebElement ele=driver.findElement(By.xpath("//a[@href='http://tutorialsninja.com/demo/']"));
		ele.click();
		
		Set<String>allTabs=driver.getWindowHandles();
		Iterator<String> it=allTabs.iterator();
		while(it.hasNext()==true) {
			String tab=it.next();
			driver.switchTo().window(tab);
			if(driver.getTitle().contains(""))
			{
				driver.switchTo().window(tab);
				driver.close();
			}
		}
	}

}
