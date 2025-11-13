package BrowserStack;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class WhrMangerApproval {

	private WebDriver driver;

	@BeforeMethod
	public void setUp() {



		System.setProperty("webdriver.chrome.driver",
				"/Users/manikantatungapalli/Downloads/chromedriver-mac-arm64/chromedriver");
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		driver.get("https://uat.grainbank.in/");

	}

	@Test

	public void testUntitled() {
		String userName = "senthoorpandians";
		String passWord = "sen123";
		String atrId = "ATR-054723";
		driver.findElement(By.id("details-button")).click();
		driver.findElement(By.id("proceed-link")).click();

		// Perform login
		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys(userName);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));

		password.sendKeys(passWord);
		driver.findElement(By.xpath("//button[contains(@class, 'login-btn')]")).click();

		String role = driver.findElement(By.xpath("//span[@class='block']")).getText();
		System.out.println(role);

		// selecting role
		if (!role.equals("Warehouse Manager")) {
			driver.findElement(By.xpath("//li[@class='dropdown right-more-icon']//a[@class='dropdown-toggle']"))
					.click();
			driver.findElement(By.xpath("//a[normalize-space()='Change Role']")).click();
			WebElement drpdown = driver.findElement(By.xpath("//select[@id='roleSelect']"));
			Select dpdown = new Select(drpdown);

			// method 1
			// dpdown.selectByVisibleText("Warehouse Manager");

			// Method 2
			List<WebElement> alloptions = dpdown.getOptions();
			for (WebElement option : alloptions) {
				if (option.getText().equals("Warehouse Manager")) {
					option.click();
					break;
				}
			}

			// driver.findElement(By.xpath("//button[normalize-space()='Ok']")).click();


		}
		else {
			System.out.println("User already has the Warehouse Manager role.");
		}
		//WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
		WebElement hamburger = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='sidebar-toggle hidden-es']")));
		hamburger.click();
		WebElement atrSubmenu = driver.findElement(By.xpath("//span[normalize-space()='All Time Request']"));
		atrSubmenu.click();
		driver.findElement(By.xpath("//a[normalize-space()='Manage Request']")).click();
		WebElement atrIdLabel = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='s_atr_id']")));

		atrIdLabel.sendKeys(atrId);
		driver.findElement(By.xpath("//button[@id='btn_submit']")).click();
		driver.findElement(By.xpath("//i[@class='fas fa-edit']")).click();
		
		
		WebElement statusDrpdown = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("e_status")));
		Select statusDpdown = new Select(statusDrpdown);
		statusDpdown.selectByVisibleText("Approve");
		
		driver.findElement(By.xpath("//button[normalize-space()='Save']"));

		
		/*
		 * List<WebElement> optionsList = statusDpdown.getOptions(); for (WebElement
		 * optionli : optionsList) { if (optionli.getText().equals("Approve")) {
		 * optionli.click(); break; }
		 * 
		 * }
		 */



	}

	@AfterMethod
	public void tearDown() {

		if (driver != null) {
			driver.quit(); // Closes the browser properly
		}

	}

}
