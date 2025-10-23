import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Waits {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

				// implicit wait
				// explicit wait
				// fluent wait
				
				// implicit wait - overall wait, driver level wait
				WebDriverManager.chromedriver().setup();
				WebDriver driver = new ChromeDriver();
				
				
				driver.get("https://www.hyrtutorials.com/p/waits-demo.html");
				driver.manage().window().maximize();
//		//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//			WebElement btn1 = driver.findElement(By.id("btn1"));
//				btn1.click();
//				
//			    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//	     		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("(//*[@placeholder=\"Textbox1\"])[1]")));
//				WebElement txtBox = driver.findElement(By.xpath("(//*[@placeholder=\"Textbox1\"])[1]"));
//			    txtBox.sendKeys("hello");
				
				// fluent wait - wait only until the condition is met
				FluentWait wait = new FluentWait(driver);
				wait.withTimeout(Duration.ofSeconds(10));
				wait.pollingEvery(Duration.ofSeconds(5));
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@placeholder=\"Textbox1\"])[1]")));
				wait.ignoring(NoSuchElementException.class);
				List<WebElement> txtBoxList = driver.findElements(By.id("txt1"));
				System.out.print(txtBoxList.size());
				txtBoxList.get(0).sendKeys("hello");
				WebElement txtBox = driver.findElement(By.xpath("(//*[@placeholder=\"Textbox1\"])[1]"));
				txtBox.sendKeys("hello");
					
				
			}



	}
	

