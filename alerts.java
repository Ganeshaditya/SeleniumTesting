package Section05;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class alerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "G:\\Soft\\chromedriver-win64_131\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.automationtesting.co.uk/popups.html");
		
		driver.findElement(By.cssSelector("#main > div > div:nth-child(8) > div > button")).click();
		driver.switchTo().alert().accept();
		
		driver.findElement(By.cssSelector("#main > div > div:nth-child(8) > div > button")).click();
		driver.switchTo().alert().accept();
		
	}

}
