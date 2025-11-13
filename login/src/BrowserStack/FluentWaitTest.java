
package BrowserStack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class FluentWaitTest {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver",
				"/Users/manikantatungapalli/Downloads/chromedriver-mac-arm64/chromedriver");

		WebDriver driver = new ChromeDriver();

		try {

			driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");

			driver.manage().window().maximize();
			driver.findElement(By.xpath("//button[normalize-space()='Start']"));

			Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(30)) // Max time to
																											// wait
					.pollingEvery(Duration.ofSeconds(5)) // Frequency of checks
					.ignoring(NoSuchElementException.class); // Exceptions to ignore during waiting

		}

		finally {

			driver.quit();
		}
	}
}  
