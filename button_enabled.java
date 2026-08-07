package Section05;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class button_enabled {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "G:\\Soft\\chromedriver-win64_131\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.automationtesting.co.uk/buttons.html");
		
		System.out.println(driver.findElement(By.cssSelector("#btn_two")).isEnabled());
		System.out.println(driver.findElement(By.cssSelector("#btn_four")).isEnabled());
		
	}

}
