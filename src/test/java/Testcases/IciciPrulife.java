package Testcases;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class IciciPrulife {

	WebDriver driver;

	@BeforeClass()
	@Parameters("browser")
	public void setUp(String browser) {

		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.iciciprulife.com/");
	}

	@Test(priority = 1)
	public void validateHomePageTitle() {
		String actualTitle = driver.getTitle();
		String expectedTitle = "Life Insurance - ICICI Prudential Life Insurance India 2026";
		Assert.assertEquals(actualTitle, expectedTitle);
	}

	@Test(priority = 2)
	public void validateTermIssurance() throws InterruptedException {
		driver.findElement(By.xpath("//span[text()='Term Insurance']")).click();
		List<WebElement> termMenuList = driver.findElements(
				By.xpath("//a/span[text()='Term Insurance']/following::ul[1]//li/a[@class='ipru-nav-links']"));
		for (WebElement allTermMenuOptions : termMenuList) {

			String subOptionsText = allTermMenuOptions.getText();
			System.out.println(subOptionsText);
			Assert.assertTrue(subOptionsText.contains("TERM INSURANCE"));
			Thread.sleep(1000);
		}
		System.out.println("-----------------------------------");
	}

	@Test(priority = 3)
	public void validateNRIPlansMenu() {

		driver.findElement(By.xpath("//a/span[text()='NRI Plans']")).click();
		List<WebElement> nriMenuList = driver
				.findElements(By.xpath("//a/span[text()='NRI Plans']/following::ul[1]/li/a[@class='ipru-nav-links']"));
		for (WebElement allNRIMenuOptions : nriMenuList) {
			String nrisubOptionsText = allNRIMenuOptions.getText();
			if (nrisubOptionsText.contains("CONTACT US")) {
				continue;
			}
			System.out.println(nrisubOptionsText);
			Assert.assertTrue(nrisubOptionsText.contains("NRI"));
		}
	}

	@Test(priority = 4)
	public void validateCorrectLoginPage() throws InterruptedException {

		driver.findElement(By.xpath("//a[@id='login-toggle']")).click();
		driver.findElement(By.xpath("//a[text()='Individual']")).click();
		Thread.sleep(1000);
		WebElement text = driver.findElement(By.xpath("//h4[text()='LOGIN AS CUSTOMER']"));
		String LoginPageText = text.getText();
		Assert.assertEquals(LoginPageText, "LOGIN AS CUSTOMER");
		System.out.println("User has redirected to Login Page Successfully");
	}

	@Test(priority = 5)
	public void validateHomePageUrlAgain() {
		driver.findElement(By.xpath("//a[text()='×']")).click();
		String actualUrl = driver.getCurrentUrl();
		Assert.assertEquals(actualUrl, "https://www.iciciprulife.com/");
	}

	@AfterClass()
	public void tearDown() {
		driver.quit();
	}
}
