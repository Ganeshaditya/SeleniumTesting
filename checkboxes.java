package Section05;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class checkboxes {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "G:\\Soft\\chromedriver-win64_131\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.automationtesting.co.uk/dropdown.html");
		
		driver.findElement(By.xpath("//*[@id=\"main\"]/div/div[1]/div[2]/label[2]")).click();
		Thread.sleep(2000);
		System.out.println(driver.findElement(By.cssSelector("[name='cb_green']")).isSelected());
	}

}
