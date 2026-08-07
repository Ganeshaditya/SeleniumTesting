package Section05;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class radio {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "G:\\Soft\\chromedriver-win64_131\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
//		
//		driver.get("https://automationtesting.co.uk/dropdown.html");
//		
//		driver.findElement(By.cssSelector("[for='demo-priority-low']")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.cssSelector("[for='demo-priority-normal']")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.cssSelector("[for='demo-priority-high']")).click();
		
//		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
//		Thread.sleep(2000);
		
//		driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys("Ganesh@gmail.com");
//		driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("hellow123");
//		driver.findElement(By.xpath("//*[@id=\"login-form\"]/div[4]/div/label[2]/span[2]")).click();
//		Thread.sleep(1000);
//		driver.findElement(By.xpath("//*[@id=\"okayBtn\"]")).click();
//		Select dropdown = new Select(driver.findElement(By.xpath("//*[@id=\"login-form\"]/div[5]/select")));
//		dropdown.selectByVisibleText("Teacher");
//		driver.findElement(By.xpath("//*[@id=\"terms\"]")).click();
//		driver.findElement(By.xpath("//*[@id=\"signInBtn\"]")).click();
		
//		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
//		driver.findElement(By.xpath("//input[@id='autosuggest']")).sendKeys("ind");
//		Thread.sleep(1000);
//		
//		List<WebElement> options = driver.findElements(By.xpath("//li[@class='ui-menu-item']"));
//		
//		System.out.println(options.size());
//		for(WebElement option : options) {
//			if(option.getText().equalsIgnoreCase("INDIA")) {
//				option.click();
//			}
//		}
		
//		driver.get("https://demo.automationtesting.in/Static.html");
//		Thread.sleep(2000);
//
//		WebElement src = driver.findElement(By.xpath("//*[@id=\"angular\"]"));
//		WebElement trg = driver.findElement(By.xpath("//*[@id=\"droparea\"]"));
//		
//		Actions temp = new Actions(driver);
//		
//		temp.dragAndDrop(src, trg).build().perform();
		
		
//		driver.get("https://the-internet.herokuapp.com/upload");
//		
//		driver.findElement(By.xpath("//*[@id=\"file-upload\"]")).sendKeys("C:/Users/LENOVO/Downloads/image-asset.jpeg");
//		driver.findElement(By.xpath("//*[@id=\"file-submit\"]")).click();
		
//		driver.get("https://www.hyrtutorials.com/p/frames-practice.html");
//		driver.findElement(By.id("name")).sendKeys("data");
//		Thread.sleep(1000);
//		driver.switchTo().frame("frm1");
//		
//		Select dropdwn = new Select(driver.findElement(By.id("selectnav1")));
//		
//		dropdwn.selectByVisibleText("-- Core Java");
//		Thread.sleep(1000);
//		driver.switchTo().defaultContent();
//		driver.findElement(By.id("name")).clear();
//		driver.findElement(By.id("name")).sendKeys("new data");
		
//		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
//		
//		String status = driver.findElement(By.id("spclearDate")).getAttribute("style");
//		
//		if(status.equalsIgnoreCase("display: none;")) {
//			System.out.println("disabled");
//		}
//		Thread.sleep(3000);
//		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
//		Thread.sleep(2000);
//		String status2 = driver.findElement(By.id("spclearDate")).getAttribute("style");
//		
//		if(status2.equalsIgnoreCase("display: block;")) {
//			System.out.println("Enabled");
//		}
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		String year = "2025";
		String month = "12";
		String date = "1";
		
		driver.findElement(By.xpath("//div[@class='react-date-picker__inputGroup']")).click();
		
		driver.findElement(By.xpath("//button[@class='react-calendar__navigation__label']")).click();
		driver.findElement(By.xpath("//button[@class='react-calendar__navigation__label']")).click();
		
		driver.findElement(By.xpath("//button[text()='"+year+"']")).click();
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div/span/div/div/div[2]/div/div/button["+month+"]/abbr")).click();
		driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[2]/div/span/div/div/div[2]/div/div/div/div[2]/button["+date+"]/abbr")).click();
	}
}
