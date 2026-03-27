package Pom;

import static org.testng.Assert.assertTrue;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.*;

import com.pom.admin.Admin;
import com.pom.dashboard.DashBoard;

public class TestFlow {

    WebDriver driver;
    Login login;
    DashBoard db;
    Admin ad;

    @BeforeClass
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        login = new Login(driver);
        db = new DashBoard(driver);
        ad = new Admin(driver);   // ✅ initialize AFTER driver
    }

    @Test(priority = 1)
    public void loginTest() {
        login.username.sendKeys("Admin");
        login.password.sendKeys("admin123");
        login.login_button.click();
    }

    @Test(priority = 2)
    public void assignTest() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(db.assign())).click();

        Assert.assertTrue(db.form().isDisplayed(), "Form not displayed");

        driver.navigate().back();
    }

    @Test(priority = 3)
    public void leaveTest() {

        db.leaveList().click();

        String expectedUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/leave/viewLeaveList";
        String actualUrl = driver.getCurrentUrl();

        Assert.assertEquals(actualUrl, expectedUrl);

        driver.navigate().back();

        boolean visi = ad.getAdminMenu().isDisplayed();
        assertTrue(visi);

        ad.clickAdminMenu();
    }

    @Test(priority = 4)
    public void pim() {
        // Add PIM test steps here
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}