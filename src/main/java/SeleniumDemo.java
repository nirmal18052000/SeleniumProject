import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SeleniumDemo {

	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.youtube.com/");
		Thread.sleep(6000);
		WebElement search = driver.findElement(By.xpath("//*[@class=\"ytSearchboxComponentInput yt-searchbox-input title\"]"));
		search.sendKeys("");
		WebElement clik = driver.findElement(By.xpath("//*[@id=\"center\"]/yt-searchbox/button/span/span/div"));
		clik.click();
		WebElement button = driver.findElement(By.xpath("//*[@id=\"video-title\"]/yt-formatted-string"));
		
		button.click();
		// WebElement emailid = driver.findElement(By.xpath("//*[@id=\"email\"]"));
	//	emailid.sendKeys("");
	//	WebElement password = driver.findElement(By.xpath("//*[@id=\"pass\"]"));
	//	password.sendKeys("");
	//	WebElement login = driver.findElement(By.xpath("//*[@class=\"_42ft _4jy0 _6lth _4jy6 _4jy1 selected _51sy\"]"));
	//	login.click();
		
	//	WebElement t = driver.findElement(By.xpath("/html/body/div/div[1]/div/div/div[2]/div[1]/main/div[5]/div/div[1]/a/div/div[1]/div/div/div"));
	//	t.click();
	//	WebElement q = driver.findElement(By.xpath("/html/body/div/div[1]/div/div/div/div[2]/div[10]/div[2]/div/div[1]/div[1]/div/div[2]/div/div/div/div[1]/div/button[2]"));
	//	q.click();
	//	WebElement s = driver.findElement(By.xpath("//*[@class=\"sc-aXZVg cBrbwn\"]"));
	//	System.out.println(s.getText());
	
	}

}
