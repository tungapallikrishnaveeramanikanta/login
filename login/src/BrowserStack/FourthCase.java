package BrowserStack;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class FourthCase {
	
	public static void main(String args[]) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"/Users/manikantatungapalli/Downloads/chromedriver-mac-arm64/chromedriver");

	WebDriver driver = new ChromeDriver();

	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
	driver.manage().window().maximize();
	
	// static dropdown
	WebElement staticDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
	Select dropdown = new Select(staticDropdown);
	dropdown.selectByIndex(3);
	System.out.println(dropdown.getFirstSelectedOption().getText());
	dropdown.selectByVisibleText("AED");
	System.out.println(dropdown.getFirstSelectedOption().getText());


	// dropdown from adding multiple times
	driver.findElement(By.id("divpaxinfo")).click();
	Thread.sleep(3000);
	for (int i = 1; i < 4; i++) {
		Thread.sleep(1000);
		driver.findElement(By.id("hrefIncAdt")).click();
	}
	Thread.sleep(3000);
	driver.findElement(By.id("btnclosepaxoption")).click();


	// Dyanamic dropdown
	driver.findElement(By.name("ctl00_mainContent_ddl_originStation1_CTXT")).click();
	Thread.sleep(3000);
	driver.findElement(By.xpath("//a[normalize-space()='Chennai (MAA)']")).click();
	Thread.sleep(2000);
	WebElement k = driver.findElement(By.xpath("(//a[normalize-space()=\"Leh (IXL)\"])[2]")); // some people don't want
																								// index so use
																								// parent-child to write
																								// xpath
	// driver.findElement(By.xpath("//div[@id=\"ctl00_mainContent_ddl_destinationStation1_CTNR\"]
	// //a[normalize-space()=\"Leh (IXL)\"]")); //parent space child
	k.click();
	System.out.println(k.getText());
	

	// Auto suggestion dropdown
	driver.findElement(By.xpath("//input[@id='autosuggest']")).sendKeys("ind");
	Thread.sleep(2000);
	List<WebElement> options = driver.findElements(By.xpath("//ul[@id='ui-id-1']/li"));
	Thread.sleep(2000);
	for (WebElement opt : options) {
		System.out.println(opt.getText());
		if (opt.getText().equalsIgnoreCase("India")) {
			opt.click();
			// System.out.println(opt.getText());
			break;
		}

	}


		List<WebElement> date = driver.findElements(By.xpath(
				"//div[@class='ui-datepicker-group ui-datepicker-group-first']//table[@class='ui-datepicker-calendar']//td[not(contains(@class, 'ui-datepicker-other-month'))]"));

		for (WebElement dt : date) {
			// Convert the text to integer and compare

			if (Integer.parseInt(dt.getText()) == 13) {
				Thread.sleep(2000);
				dt.click();
				break;
			}

		}

	driver.close();

	}

}
