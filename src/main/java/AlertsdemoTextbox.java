import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AlertsdemoTextbox {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demo.automationtesting.in/Alerts.html");
	
		Thread.sleep(2000);
		
		WebElement button = driver.findElement(By.xpath("//*[@href=\"#Textbox\"]"));
		button.click();
		
		WebElement alerts = driver.findElement(By.xpath("//*[@class=\"btn btn-info\"]"));
		alerts.click();
		
		Alert alert = driver.switchTo().alert();
		alert.sendKeys("this is alert");
		Thread.sleep(6000);
		alert.accept();
		
		
		

	}

}
