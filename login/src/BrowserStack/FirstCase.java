package BrowserStack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FirstCase {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver",
				"/Users/manikantatungapalli/Downloads/chromedriver-mac-arm64/chromedriver");

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demo.opencart.com/");
		driver.manage().window().maximize();

		driver.findElement(By.xpath("//a[text()='Components']")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(1000));

		try {
			WebElement monitorsLink = wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//div[@class='dropdown-menu show']/div/ul/li/a[normalize-space()='Monitors (2)']")));
			monitorsLink.click();

		} catch (Exception e) {

			driver.navigate().refresh();
		}

		driver.findElement(By.xpath(("//span[@class='d-none d-xl-inline']"))).click();

		// driver.quit();


	}

}
