package seleniumPracticeQns;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandleStaleElementReferenceException {

	public static void main(String[] args) {
		

		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://the-internet.herokuapp.com/dynamic_content");	
		/*
		 * WebElement content =
		 * driver.findElement(By.xpath("(//div[@class='large-10 columns'])[1]"));
		 * driver.findElement(By.linkText("click here")).click();
		 * System.out.println(content.getText());stale element reference exception will occur as the 
		 * DOM is refreshed and the element is no longer attached to the DOM. 
		 * To handle this, we need to re-locate the element after the page refreshes.
		 */
		
	/* 1st approach
	 * 	By contentLocator = By.xpath("(//div[@class='large-10 columns'])[1]");

		driver.findElement(By.linkText("click here")).click();

		// Re-locate element
		WebElement content = driver.findElement(contentLocator);

		System.out.println(content.getText()); */
		
		//By: To define locators
		By contentLocator = By.xpath("(//div[@class='large-10 columns'])[1]");
		driver.findElement(By.linkText("click here")).click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement ele=wait.until(ExpectedConditions.visibilityOfElementLocated(contentLocator));
		
		String text=driver.findElement(contentLocator).getText();
		System.out.println(text);
		
	
	}

}
