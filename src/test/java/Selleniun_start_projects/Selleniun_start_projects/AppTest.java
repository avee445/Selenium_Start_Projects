package Selleniun_start_projects.Selleniun_start_projects;

import org.junit.Test;
import org.junit.After;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.junit.Before;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import static org.junit.Assert.assertNotEquals;

import org.openqa.selenium.support.ui.Select;

public class AppTest {

	static WebDriver browser;

	@Before
	public void setup() {
		// עדכן את הנתיב לנתיב הנכון במחשב שלך!
		String driverPath = "C:\\selenium_drivers\\geckodriver-v0.36.0-win64\\geckodriver.exe";
		System.setProperty("webdriver.gecko.driver", driverPath);

		// הגדרת מיקום Firefox
		FirefoxOptions options = new FirefoxOptions();
		options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe");

		browser = new FirefoxDriver(options);
		browser.manage().timeouts().implicitlyWait(100, TimeUnit.SECONDS);

		browser.get("https://testpages.eviltester.com/styled/validation/input-validation.html");
	}

	@Test
	public void Tests1() {
		WebElement textBox = browser.findElement(By.id("firstname"));
		textBox.sendKeys("chaya");
		textBox = browser.findElement(By.id("surname"));
		textBox.sendKeys("Zilberstein");
		textBox = browser.findElement(By.id("age"));
		textBox.sendKeys("21");
		Select drpCountry = new Select(browser.findElement(By.name("country")));
		drpCountry.selectByVisibleText("Israel");
		String currentPage = browser.getCurrentUrl();
		browser.findElement(By.cssSelector("input[type='submit']")).click();
		String newPage = browser.getCurrentUrl();
		assertNotEquals(currentPage, newPage);
	}

	@After
	public void tearDown() {
		if (browser != null) {
			browser.quit();
		}
	}
}