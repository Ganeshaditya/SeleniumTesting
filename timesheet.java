package Section05;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class timesheet {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "G:\\Soft\\chromedriver-win64_131\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.ultimatix.net/");
		driver.findElement(By.cssSelector("#form1")).sendKeys("ammpat");
		driver.findElement(By.cssSelector("#proceed-button")).click();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("#easyAuth-btn")).click();
		
//		WebDriverWait wait = new WebDriverWait(driver, 5);		
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#viewFavTrend > div.favourites.ng-scope > div > div > li:nth-child(3) > a")));
		Thread.sleep(6000);
		driver.findElement(By.cssSelector("#viewFavTrend > div.favourites.ng-scope > div > div > li:nth-child(3) > a")).click();
		Object[] windowHandles=driver.getWindowHandles().toArray();
        driver.switchTo().window((String) windowHandles[1]);
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy ");
		Date date = new Date();
		String date1= dateFormat.format(date);
		Thread.sleep(4000);
		System.out.println(date1);
		driver.findElement(By.id("27/12/2024-D")).click();
		driver.findElement(By.cssSelector("#effortAssign01")).sendKeys("9");
	}

}
