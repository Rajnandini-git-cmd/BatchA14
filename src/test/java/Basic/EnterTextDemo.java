package Basic;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class EnterTextDemo {
    public static void main(String[] args) throws InterruptedException {

     
        WebDriver driver = new ChromeDriver();

   
        driver.get("https://demoapps.qspiders.com/ui?scenario=1");

  
        driver.manage().window().maximize();
         Thread.sleep(2000);

     
        driver.findElement(By.id("name")).sendKeys("Rajnandini");

       
        driver.findElement(By.id("email")).sendKeys("rajnandini@gmail.com");

     
        driver.findElement(By.id("password")).sendKeys("123456");

        Thread.sleep(2000);

    
        driver.findElement(By.xpath("//button[text()='Register']")).click();
    }
}