package Section05;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class L03_SendingData {
	
	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "G:\\Soft\\chromedriver-win64_131\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://automationtesting.co.uk/contactForm.html");
		
		driver.findElement(By.cssSelector("#contact_form > input:nth-child(1)")).sendKeys("Ganesh");
		driver.findElement(By.cssSelector("#contact_form > input:nth-child(3)")).sendKeys("aditya");
		driver.findElement(By.cssSelector("#contact_form > input:nth-child(5)")).sendKeys("ganesh@gmail.com");
		driver.findElement(By.cssSelector("#contact_form > textarea")).sendKeys("This is message field typed");
	}
}

