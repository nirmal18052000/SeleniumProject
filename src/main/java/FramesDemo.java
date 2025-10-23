import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FramesDemo {
	public static void main(String args[]) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.automationtesting.in/Frames.html");
		WebElement button = driver.findElement(By.xpath("//*[@href=\"#Multiple\"]"));
		button.click();
		
		WebElement iframeOuter = driver.findElement(By.xpath("//*[@id=\"Multiple\"]/iframe"));
		
	driver.switchTo().frame(iframeOuter);
		
	System.out.println(driver.getPageSource().contains("Nested iFrames"));
//		
		WebElement iframeInner = driver.findElement(By.xpath("/html/body/section/div/div/iframe"));
//		
		driver.switchTo().frame(iframeInner);
//		
		System.out.println(driver.getPageSource().contains("iFrame Demo"));
		
//	File firstfile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//	FileUtils.copyFile(firstfile,new File("screenshot.png"));
	
		
		
	//	driver.close();
		
		
		
		
	}

}
