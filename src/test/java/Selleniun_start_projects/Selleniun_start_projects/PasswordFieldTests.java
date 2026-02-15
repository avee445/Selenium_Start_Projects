package Selleniun_start_projects.Selleniun_start_projects;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import static org.junit.Assert.assertEquals;
import java.util.concurrent.TimeUnit;

/**
 * בדיקות שדה סיסמה - Equivalence Partitioning
 *
 * דרישה יחידה:
 * - אורך: בדיוק 7 תווים
 *
 * (אין דרישות על סוגי תווים!)
 */
public class PasswordFieldTests {

    WebDriver driver;
    private static final String PASSWORD_URL = "https://testpages.eviltester.com/apps/7-char-val/";

    @Before
    public void setUp() {
        String driverPath = "C:\\selenium_drivers\\geckodriver-v0.36.0-win64\\geckodriver.exe";
        System.setProperty("webdriver.gecko.driver", driverPath);

        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("C:\\Program Files\\Mozilla Firefox\\firefox.exe");

        driver = new FirefoxDriver(options);
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.get(PASSWORD_URL);
    }

    /**
     * TC1: תקין - כל סוגי התווים (7 תווים)
     * קלט: "Abc123*"
     * אורך: 7 ✓
     * צפוי: Valid Value
     */
    @Test
    public void test1_Valid_AllTypes() {
        testPassword("Abc123*", "Valid Value", "TC1", "7 תווים - כל הסוגים");
    }

    /**
     * TC2: תקין - חסר אות קטנה (7 תווים)
     * קלט: "ABC123*"
     * אורך: 7 ✓
     * צפוי: Valid Value
     */
    @Test
    public void test2_Valid_NoLowercase() {
        testPassword("ABC123*", "Valid Value", "TC2", "7 תווים - חסר אות קטנה");
    }

    /**
     * TC3: תקין - חסר אות גדולה (7 תווים)
     * קלט: "abc123*"
     * אורך: 7 ✓
     * צפוי: Valid Value
     */
    @Test
    public void test3_Valid_NoUppercase() {
        testPassword("abc123*", "Valid Value", "TC3", "7 תווים - חסר אות גדולה");
    }

    /**
     * TC4: תקין - חסר ספרה (7 תווים)
     * קלט: "Abcdef*"
     * אורך: 7 ✓
     * צפוי: Valid Value
     */
    @Test
    public void test4_Valid_NoDigit() {
        testPassword("Abcdef*", "Valid Value", "TC4", "7 תווים - חסר ספרה");
    }

    /**
     * TC5: תקין - חסר כוכבית (7 תווים)
     * קלט: "Abc1234"
     * אורך: 7 ✓
     * צפוי: Valid Value
     */
    @Test
    public void test5_Valid_NoAsterisk() {
        testPassword("Abc1234", "Valid Value", "TC5", "7 תווים - חסר כוכבית");
    }

    /**
     * TC6: לא תקין - ארוך מדי (8 תווים)
     * קלט: "Abc123*X"
     * אורך: 8 ✗
     * צפוי: Invalid Value
     */
    @Test
    public void test6_Invalid_TooLong() {
        testPassword("Abc123**X", "Invalid Value", "TC6", "8 תווים - ארוך מדי");
    }

    /**
     * TC7: לא תקין - קצר מדי (6 תווים)
     * קלט: "Abc12*"
     * אורך: 6 ✗
     * צפוי: Invalid Value
     */
    @Test
    public void test7_Invalid_TooShort() {
        testPassword("Abc12*", "Invalid Value", "TC7", "6 תווים - קצר מדי");
    }

    /**
     * TC8: לא תקין - קלט ריק (0 תווים)
     * קלט: ""
     * אורך: 0 ✗
     * צפוי: Invalid Value
     */
    @Test
    public void test8_Invalid_Empty() {
        testPassword("", "Invalid Value", "TC8", "0 תווים - ריק");
    }

    /**
     * פונקציית עזר לבדיקת סיסמה
     */
    private void testPassword(String password, String expectedResult, String testCase, String description) {
        WebElement charactersField = driver.findElement(By.name("characters"));
        charactersField.clear();
        charactersField.sendKeys(password);

        driver.findElement(By.name("validate")).click();

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String actualResult = driver.findElement(By.name("validation_message")).getAttribute("value");

        System.out.println(String.format("[%s] %-30s | קלט: %-12s | אורך: %d | צפוי: %-7s | התקבל: %-7s | %s",
                testCase,
                description,
                "'" + password + "'",
                password.length(),
                expectedResult,
                actualResult,
                actualResult.equals(expectedResult) ? "✓ PASS" : "✗ FAIL"));

        assertEquals(
                String.format("[%s - %s] סיסמה: '%s'", testCase, description, password),
                expectedResult,
                actualResult
        );
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}