package Basic;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass {

    public WebDriver driver;

    @BeforeClass
    public void preCondition() {

        driver = new ChromeDriver();

        
        driver.manage().window().maximize();

        
        driver.get("https://demowebshop.tricentis.com/");

        System.out.println("Browser opened and URL entered");
    }

    @AfterClass
    public void postCondition() {

        driver.quit();
        System.out.println("Browser Closed");
    }
}
