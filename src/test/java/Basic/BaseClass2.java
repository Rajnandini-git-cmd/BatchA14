package Basic;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass2 {

    public WebDriver driver;

    @BeforeClass
    public void preCondition() {

       
        driver = new ChromeDriver();

     
        driver.manage().window().maximize();

       
        driver.get("https://demowebshop.tricentis.com/");

    
        if(driver.getCurrentUrl().contains("demowebshop"))
        {
            System.out.println("DWS Page Verified");
        }

    
        driver.findElement(By.linkText("Log in")).click();

        driver.findElement(By.id("Email")).sendKeys("test123@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("123456");

        driver.findElement(By.xpath("//input[@value='Log in']")).click();
    }

    @AfterClass
    public void postCondition()
    {
        driver.findElement(By.linkText("Log out")).click();
        driver.quit();
    }
}