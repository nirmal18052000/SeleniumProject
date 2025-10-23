import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Tabledemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
				WebDriverManager.chromedriver().setup();
				WebDriver driver = new ChromeDriver();
				
				driver.get("https://www.techlistic.com/2017/02/automate-demo-web-table-with-selenium.html");
				driver.manage().window().maximize();
				WebElement tableRow = driver.findElement(By.xpath("//table[@id=\"customers\"]/tbody/tr[2]"));
				
				List<WebElement> row = driver.findElements(By.xpath("//table[@id=\"customers\"]/tbody/tr[2]"));
				for(WebElement r: row) {
					List<WebElement> cell = r.findElements(By.xpath(".//td"));
					for(WebElement c: cell) {
						String text = c.getText();
						System.out.println(text);
						
					}
				}
				
				driver.close();
			}

}
