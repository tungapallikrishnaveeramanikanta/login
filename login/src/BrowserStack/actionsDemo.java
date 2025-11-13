package BrowserStack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class actionsDemo {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver",
				"/Users/manikantatungapalli/Downloads/chromedriver-mac-arm64/chromedriver");

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Actions a = new Actions(driver);
		WebElement move = driver.findElement(By.xpath("//*[@id='nav-link-accountList']"));
		a.moveToElement(move).build().perform();
		// driver.findElement(By.xpath("//*[@id='nav-link-accountList']"));
		driver.findElement(By.xpath("//*[@id='nav-link']"));

	}

}
