package Selleniun_start_projects.Selleniun_start_projects;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import static org.junit.Assert.assertEquals;
import java.util.concurrent.TimeUnit;

/**
 * מחלקת בדיקות למחשבון אונליין
 * בודקת את תקינות הפעולות: חיבור, חיסור וכפל
 */
public class CalculatorTests {

    WebDriver driver;

    @Before
    public void setUp() {
        // הגדרת נתיב הדרייבר
        String driverPath = "C:\\selenium_drivers\\geckodriver-v0.36.0-win64\\geckodriver.exe";
        System.setProperty("webdriver.gecko.driver", driverPath);

        // הגדרת מיקום Firefox
        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe");

        // הפעלת הדפדפן
        driver = new FirefoxDriver(options);
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        // כניסה לאתר המחשבון
        driver.get("https://testpages.eviltester.com/styled/apps/calculator.html");
    }

    // ============ בדיקות חיבור (2 מקרים) ============

    /**
     * בדיקה 1 לחיבור: 2 + 3 = 5
     */
    @Test
    public void testAddition1() {
        driver.findElement(By.id("button02")).click();
        driver.findElement(By.id("buttonplus")).click();
        driver.findElement(By.id("button03")).click();
        driver.findElement(By.id("buttonequals")).click();
        assertResult("5");
    }

    /**
     * בדיקה 2 לחיבור: 5 + 5 = 10
     */
    @Test
    public void testAddition2() {
        driver.findElement(By.id("button05")).click();
        driver.findElement(By.id("buttonplus")).click();
        driver.findElement(By.id("button05")).click();
        driver.findElement(By.id("buttonequals")).click();
        assertResult("10");
    }

    // ============ בדיקות חיסור (2 מקרים) ============

    /**
     * בדיקה 1 לחיסור: 9 - 4 = 5
     */
    @Test
    public void testSubtraction1() {
        driver.findElement(By.id("button09")).click();
        driver.findElement(By.id("buttonminus")).click();
        driver.findElement(By.id("button04")).click();
        driver.findElement(By.id("buttonequals")).click();
        assertResult("5");
    }

    /**
     * בדיקה 2 לחיסור: 8 - 2 = 6
     */
    @Test
    public void testSubtraction2() {
        driver.findElement(By.id("button08")).click();
        driver.findElement(By.id("buttonminus")).click();
        driver.findElement(By.id("button02")).click();
        driver.findElement(By.id("buttonequals")).click();
        assertResult("6");
    }

    // ============ בדיקות כפל (2 מקרים) ============

    /**
     * בדיקה 1 לכפל: 3 × 3 = 9
     */
    @Test
    public void testMultiplication1() {
        driver.findElement(By.id("button03")).click();
        driver.findElement(By.id("buttonmultiply")).click();
        driver.findElement(By.id("button03")).click();
        driver.findElement(By.id("buttonequals")).click();
        assertResult("9");
    }

    /**
     * בדיקה 2 לכפל: 2 × 4 = 8
     */
    @Test
    public void testMultiplication2() {
        driver.findElement(By.id("button02")).click();
        driver.findElement(By.id("buttonmultiply")).click();
        driver.findElement(By.id("button04")).click();
        driver.findElement(By.id("buttonequals")).click();
        assertResult("8");
    }

    /**
     * פונקציית עזר להשוואת התוצאה
     * @param expected התוצאה המצופה
     */
    private void assertResult(String expected) {
        try {
            Thread.sleep(1000); // המתנה לעדכון התצוגה
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        String result = driver.findElement(By.id("calculated-display")).getAttribute("value");
        assertEquals(expected, result);
    }

    /**
     * סגירת הדפדפן אחרי כל בדיקה
     */
    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}