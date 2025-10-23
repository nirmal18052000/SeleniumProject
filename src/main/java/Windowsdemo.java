import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Windowsdemo {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
	
				WebDriverManager.chromedriver().setup();
				WebDriver driver = new ChromeDriver();
				
				driver.get("https://www.selenium.dev/selenium/web/window_switching_tests/page_with_frame.html");
				driver.manage().window().maximize();
				System.out.println(driver.getWindowHandle());

			
				Thread.sleep(10000);
		    	driver.findElement(By.id("a-link-that-opens-a-new-window")).click();
		     	System.out.println(driver.getWindowHandle());
				
			    Object[] windowHandles = driver.getWindowHandles().toArray();
				
				for(Object windowHandle: windowHandles) {
					System.out.println(windowHandle.toString());
				}
				driver.switchTo().window((String) windowHandles[1]);
				
				System.out.println(driver.getTitle());
				
				driver.quit();
				
				
			}

		}

	


