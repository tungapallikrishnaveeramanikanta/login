package BrowserStack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoanApproval {

	public static void main(String[] args) {

		String userName = "rakeshc10";
		String password = "037306";
		System.setProperty("webdriver.chrome.driver",
				"/Users/manikantatungapalli/Downloads/chromedriver-mac-arm64/chromedriver");

		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://newuat.grainbank.in/login");
		driver.manage().window().maximize();

		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(userName);
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
		driver.switchTo().frame("a-j9rkybanlehh");
		try {
			driver.findElement(By.xpath("//div[@class='recaptcha-checkbox-border']")).click();
		} catch (Exception e) {
			System.out.println("Element not found: " + e.getMessage());

		}
		driver.switchTo().defaultContent();

		driver.findElement(By.className("login-form-button login-form-margin margin-right-top ant-btn ant-btn-primary"))
				.click();

		driver.close();

	}
}
