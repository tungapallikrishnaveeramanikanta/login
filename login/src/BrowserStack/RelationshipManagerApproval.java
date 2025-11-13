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

public class RelationshipManagerApproval {


	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver",
				"/Users/manikantatungapalli/Downloads/chromedriver-mac-arm64/chromedriver");
		WebDriver driver = new ChromeDriver();
		String userName = "rakeshc10";
		String passWord = "037306";
		String atrId = "ATR-029626";
		String ltId = "LT-0024521";
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		driver.get("https://uat.grainbank.in/");
		driver.findElement(By.id("details-button")).click();
		driver.findElement(By.id("proceed-link")).click();

		// Perform login
		WebElement username = driver.findElement(By.id("email"));
		username.sendKeys(userName);
		WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));

		password.sendKeys(passWord);
		driver.findElement(By.xpath("//button[contains(@class, 'login-btn')]")).click();

		String role = driver.findElement(By.xpath("//span[@class='block']")).getText();
		System.out.println(role);

		if (!role.equals("Relationship Manager")) {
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
				if (option.getText().equals("Relationship Manager")) {
					option.click();
					break;
				}
			}

			// driver.findElement(By.xpath("//button[normalize-space()='Ok']")).click();
//			WebElement okButton = wait
//					.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Ok']")));
//			okButton.click();

		} else {
			System.out.println("User already has the Relationship Manager role.");
		}

		WebElement hamburger = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='sidebar-toggle hidden-es']")));
		hamburger.click();
		WebElement atrSubmenu = driver.findElement(By.xpath("//span[normalize-space()='All Time Request']"));
		atrSubmenu.click();
		driver.findElement(By.xpath("//a[normalize-space()='Logistic Task']")).click();

		WebElement atrIdLabel = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='s_atr_id']")));

		atrIdLabel.sendKeys(atrId);

		WebElement lt = driver.findElement(By.id("s_task_id"));
		lt.click();
		lt.sendKeys(ltId);

		driver.findElement(By.xpath("//button[@id='btn_submit']")).click();


		// i[@class='fas fa-edit']) - this xpath refers both list of edit and not
		// editing icons data
//
//		List<WebElement> editIcon = driver.findElements(By.xpath("//a[@data-tooltip='Edit']/i[@class='fas fa-edit']"));
//		System.out.println("Total no of edit icons: " + editIcon.size());
//		for (int i = 0; i <= editIcon.size(); i++) {
//			editIcon.get(i).click();
//			WebElement stats = driver.findElement(By.id("i_is_approved"));
//			Select st = new Select(stats);
//			st.selectByVisibleText("Approve");
//
//			WebElement back = wait
//					.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[normalize-space()='Back']")));
//			JavascriptExecutor js = (JavascriptExecutor) driver;
//			js.executeScript("arguments[0].click();", back);
//
//
//		}

		WebElement editicon = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[@class='fas fa-edit']")));

		editicon.click();


		WebElement stats = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("i_is_approved")));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", stats);
		stats = wait.until(ExpectedConditions.elementToBeClickable(stats));
		Select st = new Select(stats);
		st.selectByVisibleText("Approve");

		// Wait for the "Back" button to be present
		WebElement back = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[normalize-space()='Back']")));

		// Scroll to the "Back" button smoothly
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", back);

		// Ensure the "Back" button is clickable before clicking
		wait.until(ExpectedConditions.elementToBeClickable(back)).click();




	}

}
