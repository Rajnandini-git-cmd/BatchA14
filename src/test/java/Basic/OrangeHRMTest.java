package Basic;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class OrangeHRMTest {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://opensource-demo.orangehrmlive.com/");
    }

    @Test
    public void testAdminPage() throws InterruptedException {

      
        Assert.assertTrue(driver.getCurrentUrl().contains("orangehrm"), "URL is not correct");

        
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

       
        driver.findElement(By.xpath("//span[text()='Admin']")).click();

        
      
        
        driver.findElement(By.xpath("//button[normalize-space()='Add']")).click();

        Thread.sleep(2000);

       
        driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"))
                .sendKeys("TestUser");

        driver.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys("Test@123");

        driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("Test@123");

       
        driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();

        
        try {
            if (driver.getPageSource().contains("Success")) {
                System.out.println("Data saved successfully");
            } else {
                Assert.fail("Data not saved");
            }
        } catch (Exception e) {
            Assert.fail("Error while saving data");
        }
    }

    @AfterClass
    public void teardown() {
        driver.quit();
    }
}