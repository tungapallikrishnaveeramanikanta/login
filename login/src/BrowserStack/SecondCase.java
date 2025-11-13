package BrowserStack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class SecondCase {

	public static void main(String[] args) {
		// Specify the path to your ChromeDriver
		System.setProperty("webdriver.chrome.driver",
				"/Users/manikantatungapalli/Downloads/chromedriver-mac-arm64/chromedriver");


		// Initialize WebDriver
		WebDriver driver = new ChromeDriver();

		// Set timeout and maximize window
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

		try {

			driver.get("https://uat.grainbank.in/");


			driver.findElement(By.id("details-button")).click();
			driver.findElement(By.id("proceed-link")).click();

			// Perform login
			WebElement username = driver.findElement(By.id("email"));
			username.sendKeys("kishork");
			WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));

			password.sendKeys("Ergos@20");
			driver.findElement(By.xpath("//button[contains(@class, 'login-btn')]")).click();

			// Additional actions...

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// Close the browser
			driver.quit();
		}
	}
}
