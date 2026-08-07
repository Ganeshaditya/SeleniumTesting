package Section05;

import java.util.ArrayList;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;


public class browserTabs {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "G:\\Soft\\chromedriver-win64_131\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.automationtesting.co.uk/browserTabs.html");
		
		for(int i=0;i<4;i++) {
			driver.findElement(By.cssSelector("#main > div > div > div > form > input[type=submit]")).click();
		}
		
		ArrayList<String> windowsHandles = new ArrayList<String>(driver.getWindowHandles());
		System.out.println(windowsHandles.reversed());
		
		
		for(String iterator: windowsHandles.reversed()) {
			driver.switchTo().window(iterator);
			System.out.println(iterator);
			Thread.sleep(2000);
		}
		
		driver.switchTo().window(windowsHandles.get(0));
		
	}

}
