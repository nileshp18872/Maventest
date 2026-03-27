package tests;

import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.*;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class test2 {
	public WebDriver driver;
	@ BeforeTest
	public void testbefore() {
		
		driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		
	}
	
	@ Test
	public void selectCountry() throws InterruptedException {
	
		
		driver.findElement(By.id("autocomplete")).sendKeys("ba");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//li[@class=\"ui-menu-item\" and .//text()=\"Cuba\"]")).click();
		
		Thread.sleep(5000);
	}
	
	@Test
	public void printCountry() throws InterruptedException {
		driver.findElement(By.id("autocomplete")).sendKeys("ba");
		Thread.sleep(1000);
		
		List<WebElement> option = driver.findElements(By.xpath("//ul[@id=\"ui-id-1\"]//li"));
		int count = option.size();
		String[] cname = new String[count];
		int i=0;
		for(WebElement ele: option) {
			//System.out.println(ele.getText());
			cname[i]=ele.getText();
			i++;
		}
		
		for(i=0;i<count;i++) {
			System.out.println(cname[i]);
			
		}
		
		
		
	}
	
	@Test
	public void assertions() {
		SoftAssert as = new SoftAssert();
		as.assertEquals(13, 14,"Both Num are mismatched");
		
		String mstr = "Nilesh Panchal";
		as.assertTrue(mstr.contains("Nilesh"),"Consition-1");
		as.assertTrue(mstr.contains("Mukesh"), "Condition-2");
		
		as.assertFalse(mstr.contains("Patel"),"Condition-3");
		as.assertFalse(mstr.contains("Panchal"),"Condition-4");
		as.assertAll();
		
	}
	
	@ AfterTest
	public void testafter() {
		
		driver.quit();
	}

}
