package seleniumPracticeQns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClass_Demo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");	
		
	//	driver.get("https://www.flipkart.com/");	
		WebElement dropdown=driver.findElement(By.xpath("//select[@id='country']"));
		Select sel=new Select(dropdown);
	//	sel.selectByIndex(2);
		//String str=sel.getFirstSelectedOption().getText();
		
		List<WebElement> li=sel.getOptions();
		
		for(WebElement ele:li)
		{
			if(ele.getText().equals("Canada"))
			{
				ele.click();
			}
				
		} 
	/*	driver.findElement(By.cssSelector("span[role='button']")).click();
		WebElement search=driver.findElement(By.xpath("(//input[contains(@placeholder,'Search for')])[1]"));
		search.sendKeys("smart");
		
		List<WebElement> suggestions=driver.findElements(By.cssSelector("ul[class^='VCp']>li"));
		
		for(WebElement ele:suggestions)
		{
			if(ele.getText().contains("smartphone"))
			{
				ele.click();
			}
		}
		*/
		
		

	}

}
