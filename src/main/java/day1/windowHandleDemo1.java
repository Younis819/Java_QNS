package day1;

import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class windowHandleDemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//we have two tabs. switch back to the parent window
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.qafox.com/selenium/selenium-practice/");
		WebElement ele=driver.findElement(By.xpath("//a[@href='http://tutorialsninja.com/demo/']"));
		ele.click();
		Set<String>allTabs=driver.getWindowHandles();
		System.out.println(allTabs);
		ArrayList<String> list=new ArrayList<String>(allTabs);
		System.out.println(list);
		driver.switchTo().window(list.get(0));
		driver.close();

	}

}
