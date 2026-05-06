package Testcases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AmazonReturns_Orders {
	WebDriver driver;
	
	@BeforeMethod()
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");	
	}

	@Test()
	public void returnsOrders()
	{
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
	WebElement returns=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@id='nav-orders']")));
	returns.click();
	}
	
	@AfterMethod()
	public void tearDown()
	{
		driver.quit();
	}
	
	
	
	

}
