package day1;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.opkey.com/");
		WebElement ele=driver.findElement(By.xpath("//a[@href='https://www.linkedin.com/company/opkey/']"));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(true);", ele);
		js.executeScript("arguments[0].click();", ele);
	
		//send the value
        WebElement searchBox = driver.findElement(By.name("q"));
        js.executeScript("arguments[0].value='Selenium Testing';", searchBox);
		
		//Scroll down by pixels
		js.executeScript("window.scrollBy(0,500)"); // Scrolls down 500 pixels
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)"); //scroll down to bottom
		
       //scroll up
		js.executeScript("window.scrollBy(0,-500)"); // Scrolls up 500 pixels
		js.executeScript("window.scrollTo(0,0)"); //Scroll to the top of the page
		
		
	}

}
