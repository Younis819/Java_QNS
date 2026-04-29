package day1;

import org.openqa.selenium.interactions.Actions;

import java.io.File;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.*;

public class Practice {
	static WebDriver driver;
	public static void mouseHoverElement(WebElement ele) throws Exception
	{
		try {
			Actions act=new Actions(driver);
			act.moveToElement(ele).build().perform();
		} catch(Exception e)
		{
			throw e;
		}
		
	}

	
	public boolean isElementEnabled(WebElement ele)
	{
		boolean status=ele.isEnabled();
		if(status==true)
		{
			System.out.println("Element is enabled");
		}
		else
		{
			System.out.println("Element is disabled");
		}
		return status;
	}
	public static String alert_accept()
	{
		Alert al=driver.switchTo().alert();
		String str=al.getText();
		al.accept();
		return str;
	}
	
	public static WebDriver fn_defaultcontentofiframe()
	{
		driver.switchTo().defaultContent();
		return driver;
	}
	public static WebDriver switchFrame(WebElement ele)
	{
		driver.switchTo().frame(ele);
		
		return driver;
	}
	
	public static String getScreenShot()
	{
		TakesScreenshot ts=(TakesScreenshot) driver;
		File srcFile=ts.getScreenshotAs(OutputType.FILE);
		String trgetFilePath=System.getProperty("user.dir")+"\\screenshots.png";
	    File targetFile=new File(trgetFilePath);
	    srcFile.renameTo(targetFile);
	    return trgetFilePath;
		
	}
	public static void actionSendkeys(WebElement ele,String value)
	{
		Actions ac=new Actions(driver);
		ac.sendKeys(ele,value, Keys.ENTER).build().perform();
	}
	
	public static void setValueJavaScript(WebElement ele)
	{
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].value='hello';", ele);
	}
	
	public static void clickValueJavaScript(WebElement ele)
	{
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()",ele);
	}

	public static void scrollDown()
	{
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");
	}
	public static void scrollup()
	{
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,0)");
	}
	
	public static void switchToWindowHandle(String vlaue)
	{
		Set<String> all=driver.getWindowHandles();
		Iterator<String>it=all.iterator();
		while(it.hasNext()==true)
		{
			String windowHandle=it.next();
			driver.switchTo().window(windowHandle);
			if(driver.getTitle().contains(vlaue))
			{
				driver.switchTo().window(windowHandle);
			}
		}
	}
	public static void switchwindows()
	{
		String parentid=driver.getWindowHandle();
		Set<String>all=driver.getWindowHandles();
		
		for(String single:all)
		{
			if(!single.equals(parentid))
			{
				driver.switchTo().window(single);
			}
			
			
		}
		driver.switchTo().window(parentid);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method 

		TakesScreenshot ts=(TakesScreenshot) driver;
		File srcFile=ts.getScreenshotAs(OutputType.FILE);
		String targetFilePath=".png";
		File targetFile=new File(targetFilePath);
		srcFile.renameTo(targetFile);
	
		

	}

}
