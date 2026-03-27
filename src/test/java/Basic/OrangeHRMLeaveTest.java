package Basic;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class OrangeHRMLeaveTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    
        driver.get("https://opensource-demo.orangehrmlive.com/");

     
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        
        driver.findElement(By.xpath("//span[text()='Leave']")).click();

       
        driver.findElement(By.xpath("//a[text()='Apply']")).click();

      
        WebElement leaveType = driver.findElement(By.xpath("//label[text()='Leave Type']/following::div[1]"));
        leaveType.click();

       
        driver.findElement(By.xpath("//label[text()='From Date']/following::input[1]")).sendKeys("2026-03-10");
        driver.findElement(By.xpath("//label[text()='To Date']/following::input[1]")).sendKeys("2026-03-12");

      
        driver.findElement(By.xpath("//textarea")).sendKeys("Personal Work");

      
        driver.findElement(By.xpath("//button[@type='submit']")).click();

     
        driver.findElement(By.xpath("//a[text()='My Leave']")).click();

        
        driver.findElement(By.xpath("//a[text()='Leave List']")).click();

      
        driver.findElement(By.xpath("//a[text()='Assign Leave']")).click();

     
        driver.findElement(By.xpath("//span[text()='Time']")).click();

     
        driver.findElement(By.xpath("//a[text()='My Timesheets']")).click();

    }
}



