package tests;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.*;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;



import pages.orangepage;

public class orangetest {
	public WebDriver driver;

	@BeforeTest
	public void beforetest() {

		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));

	}

	@Test
	public void test() {
		orangepage page = new orangepage(driver);
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		page.getusername().sendKeys("admin");
		page.getpassword().sendKeys("admin123");
		page.presssignIn().click();
	}
	
	@Test
	public void loginfromexcel() throws IOException {
		FileInputStream file = new FileInputStream("D:\\NILESH\\Eclipse-workspace\\MavenTest\\Data\\testdata.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet = workbook.getSheetAt(0);
		int rowl= sheet.getLastRowNum();
		
		for(int i=1, j=0;i<=rowl;i++,j++) {
			Row row =sheet.getRow(i);
		    System.out.println(row.getCell(j).getStringCellValue());
		    System.out.println(row.getCell(j+1).getStringCellValue());
		}
	}

	@Test
	public void test222() throws IOException {
		FileInputStream fs = new FileInputStream("D:\\NILESH\\Eclipse-workspace\\MavenTest\\Data\\testdata.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(fs);
		XSSFSheet sh = wb.getSheetAt(0);
		int rowcount = sh.getLastRowNum();
		for(int i=1,j=0;i<=rowcount;i++,j++) {
			Row row = sh.getRow(i);
			System.out.println(row.getCell(j));
			System.out.println(row.getCell(j+1));
			driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			orangepage page = new orangepage(driver);
			page.getusername().sendKeys(row.getCell(j).getStringCellValue());
			page.getpassword().sendKeys(row.getCell(j+1).getStringCellValue());
			page.presssignIn().click();
			
			
		}
		
		
		
	}
	@AfterTest
	public void aftertest() {
		driver.quit();
	}

}
