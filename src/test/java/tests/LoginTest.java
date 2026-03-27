package tests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pages.LoginPage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
	
	public WebDriver driver;
	
	@BeforeTest
	public void beforetest() {
		
		driver = new ChromeDriver();
	
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
		
	}
	
	@Test
	public void testLogin() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        
        LoginPage loginpage = new LoginPage(driver);
        
        loginpage.getusername().sendKeys("Admin");
        loginpage.getpassword().sendKeys("admin123");
        loginpage.getsubmit().click();
        
        
        
	}

	@AfterTest
	public void aftertest() {
		//driver.quit();
	}
}
