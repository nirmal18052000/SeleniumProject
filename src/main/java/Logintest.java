import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Logintest {

		@Test
		public void loginTest() throws Exception {
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			driver.get("https://www.saucedemo.com/");
			Loginpage loginPage = new Loginpage(driver);
			loginPage.doLogin();
			
			Thread.sleep(10000);
			
		    
		    driver.close();
		}

	}


