package BrowserStack;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


public class SupervisorApproval {



	public static void main(String[] args) {


		System.setProperty("webdriver.chrome.driver",
				"/Users/manikantatungapalli/Downloads/chromedriver-mac-arm64/chromedriver");
		WebDriver driver = new ChromeDriver();
		String userName = "rakeshc10";
		String passWord = "037306";
		String ltId = "LT-0053272";

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		driver.get("https://uat.grainbank.in/");
		driver.findElement(By.id("details-button")).click();
		driver.findElement(By.id("proceed-link")).click();
		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys(userName);
		WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));

		password.sendKeys(passWord);
		driver.findElement(By.xpath("//button[contains(@class, 'login-btn')]")).click();

		String role = driver.findElement(By.xpath("//span[@class='block']")).getText();
		System.out.println(role);

		if (!role.equals("Supervisor")) {
			driver.findElement(By.xpath("//li[@class='dropdown right-more-icon']//a[@class='dropdown-toggle']"))
					.click();
			driver.findElement(By.xpath("//a[normalize-space()='Change Role']")).click();
			WebElement drpdown = driver.findElement(By.xpath("//select[@id='roleSelect']"));
			Select dpdown = new Select(drpdown);

			List<WebElement> alloptions = dpdown.getOptions();
			for (WebElement option : alloptions) {
				if (option.getText().equals("Supervisor")) {
					option.click();
					break;
				}
			}

		} else {
			System.out.println("User already has the Supervisor role.");
		}

		WebElement hamburger = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='sidebar-toggle hidden-es']")));
		hamburger.click();
		WebElement atrSubmenu = driver.findElement(By.xpath("//span[normalize-space()='All Time Request']"));
		atrSubmenu.click();
		driver.findElement(By.xpath("//a[normalize-space()='Logistic Task']")).click();

		WebElement lt = driver.findElement(By.id("s_task_id"));
		lt.click();
		lt.sendKeys(ltId);

		driver.findElement(By.xpath("//button[@id='btn_submit']")).click();

		WebElement editicon = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[@class='fas fa-edit']")));

		editicon.click();
		WebElement stats = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("i_is_approved")));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", stats);
		stats = wait.until(ExpectedConditions.elementToBeClickable(stats));
		Select st = new Select(stats);
		st.selectByVisibleText("Stock Deposit");

		// Wait for the "Back" button to be present
		WebElement back = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[normalize-space()='Back']")));

		// Scroll to the "Back" button smoothly
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", back);

		// Ensure the "Back" button is clickable before clicking
		wait.until(ExpectedConditions.elementToBeClickable(back)).click();
	}

}
