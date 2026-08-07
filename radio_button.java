package Section05;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class radio_button {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "G:\\Soft\\chromedriver-win64_131\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.automationtesting.co.uk/dropdown.html");
		
		driver.findElement(By.cssSelector("#main > div > div:nth-child(5) > div:nth-child(1) > div:nth-child(3) > label")).click();
		//System.out.println(driver.findElement(By.cssSelector("#demo-priority-low")).isSelected());
		
	}

}
