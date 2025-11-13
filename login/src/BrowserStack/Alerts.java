package BrowserStack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {

	public static void main(String[] args) throws InterruptedException {

		String text = "Mani";
		String test = "raju";
		System.setProperty("webdriver.chrome.driver",
				"/Users/manikantatungapalli/Downloads/chromedriver-mac-arm64/chromedriver");

		WebDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		WebElement ale = driver.findElement(By.id("name"));
		ale.sendKeys(text);
		Thread.sleep(2000);
		driver.findElement(By.id("alertbtn")).click();
		System.out.println(driver.switchTo().alert().getText());
		Thread.sleep(2000);
		driver.switchTo().alert().accept();

		ale.sendKeys(test);
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[value='Confirm']")).click();
		driver.switchTo().alert().dismiss();

		driver.close();

	}

}
