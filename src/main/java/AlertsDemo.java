import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AlertsDemo {
	
	public static void main(String[] args) throws Exception {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.automationtesting.in/Alerts.html");
	
		Thread.sleep(2000);
		
		WebElement button = driver.findElement(By.xpath("//*[@href=\"#OKTab\"]"));
		button.click();
		
		WebElement alerts = driver.findElement(By.xpath("//*[@id=\"OKTab\"]/button"));
		alerts.click();
		
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		
		
	//	driver.close();
	}

}
