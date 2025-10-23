import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Mouseactionsdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
				WebDriverManager.chromedriver().setup();
				WebDriver driver = new ChromeDriver();
				driver.get("https://www.testautomationstudio.com/demo/actions/");
				
				// single click
				// double click
				// click and hold
				// contextClick
				// drag and drop
				// move to element
				// move by offset
				// release
				
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				
				Actions action = new Actions(driver);
		//		WebElement button = driver.findElement(By.id("action1"));
			//	action.click(button).perform();
				
				
				WebElement contextClk = driver.findElement(By.id("action3"));
			    action.contextClick(contextClk).perform();
			    contextClk.sendKeys("hello");
				
				
				// drag and drop
		//		WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"sortable1\"]/li[1]"));
			//	WebElement ele2 = driver.findElement(By.xpath("//*[@id=\"sortable2\"]/li[1]"));
				
		//		action.dragAndDrop(ele2, ele1).build().perform();
				
			//	WebElement mouseHover = driver.findElement(By.xpath("//*[@id=\"xpathMenu\"]"));
		//		action.moveToElement(mouseHover).perform();
				
	          //	button.click();
				
				
				
				
				
				
				
			}

		

	}


