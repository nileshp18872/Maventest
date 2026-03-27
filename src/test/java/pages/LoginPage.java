package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
	public WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	
	//Username
	By username = By.xpath("//input[@placeholder='Username']");
	public WebElement getusername() {
		return driver.findElement(username);
	}
	
	//Password
	By password = By.xpath("//input[@placeholder='Password']");
	public WebElement getpassword() {
		return driver.findElement(password);
	}
	
	//submit button
	By submit = By.xpath("//button[normalize-space()='Login']");
	public WebElement getsubmit() {
		return driver.findElement(submit);
	}
	
	
}
