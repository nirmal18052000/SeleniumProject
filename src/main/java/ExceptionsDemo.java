import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.netty.handler.timeout.TimeoutException;

public class ExceptionsDemo {
	
	public static void main (String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
	 
		driver.manage().window().maximize();
		
//		try {
//			System.out.println("Test 1:No such element exception");
//			driver.get("https://practicetestautomation.com/practice-test-exceptions/");
//			
//			driver.findElement(By.id("add_btn")).click();
//			
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id='row2']/input")));
//			
//			driver.findElement(By.xpath("//*[@id='row2']/input"));
//			
//		} catch(NoSuchElementException e) {
//			System.out.println("no such element exception as expected");
//			
//		}
		
//		try {
//			System.out.println("Element not interactable Exception");
//			
//			driver.get("https://practicetestautomation.com/practice-test-exceptions/");
//			
//			driver.findElement(By.id("add_btn")).click();
//			
//		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(6));
//			WebElement secondinput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='row2']/input")));
//			secondinput.sendKeys("nirmal");
//		
//			driver.findElement(By.name("Save")).click();
//			
//			
//		} catch(ElementNotInteractableException e) {
//			System.out.println("Element not interactable Exception as expected");
//		}
		
//		try {
//			System.out.println("Invalid element state exception");
//			driver.get("https://practicetestautomation.com/practice-test-exceptions/");
//			WebElement row1input = driver.findElement(By.xpath("//*[@id=\"row1\"]/input"));
//			row1input.clear();
//		} catch (InvalidElementStateException e) {
//			System.out.println("caught invalid element exception as expected");
//			
//		}
//      }
//
//     try {
//          // =============== Test Case 4: StaleElementReferenceException ===============
//          System.out.println("\n🔸 Test 4: StaleElementReferenceException");
//          driver.get("https://practicetestautomation.com/practice-test-exceptions/");
//
//          WebElement instructions = driver.findElement(By.id("instructions"));
//          driver.findElement(By.id("add_btn")).click();
//          // The 'instructions' element is removed after clicking Add
//          instructions.getText();  // → stale element reference
//
//      } catch (StaleElementReferenceException e) {
//          System.out.println("✅ Caught StaleElementReferenceException as expected");
//      }
		   try {
	            // =============== Test Case 5: TimeoutException ===============
	            System.out.println("\n🔸 Test 5: TimeoutException");
	            driver.get("https://practicetestautomation.com/practice-test-exceptions/");
	            driver.findElement(By.id("add_btn")).click();
	
	            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));
	            shortWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='row2']/input")));
	            // Element takes ~5 seconds to appear → timeout at 3s
	
	        } catch (TimeoutException e) {
	            System.out.println("✅ Caught TimeoutException as expected");
	        }
	

	}
}

	  