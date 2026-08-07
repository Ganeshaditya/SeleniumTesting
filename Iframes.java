package Section05;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframes {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "G:\\Soft\\chromedriver-win64_131\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.automationtesting.co.uk/iframes.html");
		
		driver.switchTo().frame(0);
		
		driver.findElement(By.cssSelector(".toggle")).click();
		
		driver.switchTo().parentFrame();
		driver.findElement(By.cssSelector(".toggle")).click();
		
		driver.switchTo().frame(1);
		driver.findElement(By.cssSelector("#movie_player > div.ytp-cued-thumbnail-overlay > button")).click();
	}

}
