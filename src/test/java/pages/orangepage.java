package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class orangepage {
	public WebDriver driver;

	public orangepage(WebDriver driver) {

		this.driver = driver;
	}

	
	// username
	By user = By.xpath("//input[@name=\"username\"]");
    public WebElement getusername() {
    	return driver.findElement(user);
    }
	
	// password
	By password = By.xpath("//input[@name=\"password\"]");
	public WebElement getpassword() {
		return driver.findElement(password);
	}

	// signIn
	By signIn = By.xpath("//button[@type=\"submit\"]");
    public WebElement presssignIn() {
    	return driver.findElement(signIn);
    }
}
