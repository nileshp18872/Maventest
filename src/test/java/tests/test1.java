package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.*;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class test1 {

	public WebDriver driver;

	@BeforeTest
	public void beforetest() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10000));

	}

	@Test
	public void test() throws InterruptedException {
		
		
		//driver.get("https://demoqa.com/select-menu");
		//WebElement drop = driver.findElement(By.id("oldSelectMenu"));
		//Select sel = new Select(drop);
		//sel.selectByVisibleText("Yellow");
		
		//driver.findElement(By.xpath("(//div[@class=\"css-19bb58m\"])[1]")).click();
		//driver.findElement(By.xpath("(//div[@class=\"css-10wo9uf-option\"])[3]")).click();
		
		
		//driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		//driver.findElement(By.id("autocomplete")).sendKeys("ba");
		//driver.findElement(By.xpath("(//li[@class=\"ui-menu-item\"])[3]")).click();
		//driver.findElement(By.xpath("//li[@class=\"ui-menu-item\" and .//text()=\"Aruba\"]")).click();
		
		
		
		driver.get("https://www.makemytrip.com/flights/");
		driver.findElement(By.xpath("//span[@class=\"commonModal__close\"]")).click();
		//WebElement frm = driver.findElement(By.xpath("//div[contains(@class,\"tp-dt-enhanced-floating\")]"));
		//driver.switchTo().frame(frm);
		
		
		//driver.findElement(By.xpath("//div[@class=\"tp-dt-header-icon\"]")).click();
		//driver.findElement(By.xpath("//div[@class=\"flightWidgetSection appendBottom40\"]")).click();
		
		driver.findElement(By.xpath("//input[@placeholder=\"From\"]")).sendKeys("ben");
		Thread.sleep(5000);
		driver.findElement(By.xpath("(//li[@role=\"option\"])[4]")).click();
		
			
		
		Thread.sleep(50000);
		
		
		
		
		
     
	}

	@AfterTest
	public void aftertest() {
		driver.quit();
	}

}
