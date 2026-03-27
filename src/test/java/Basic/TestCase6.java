package Basic;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

public class TestCase6 extends BaseClass {

    @Test
    public void socialMediaTest() throws InterruptedException {

     
        if(driver.getCurrentUrl().contains("demowebshop"))
        {
            System.out.println("URL Verified");
        }

    
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys("test@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

      
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,5000)");

      
        driver.findElement(By.xpath("//a[contains(@href,'facebook')]")).click();
        driver.findElement(By.xpath("//a[contains(@href,'twitter')]")).click();
        driver.findElement(By.xpath("//a[contains(@href,'youtube')]")).click();
        driver.findElement(By.xpath("//a[contains(@href,'google')]")).click();
        driver.findElement(By.xpath("//a[contains(@href,'rss')]")).click();

      
        String parent = driver.getWindowHandle();

     
        Set<String> windows = driver.getWindowHandles();

        for(String w : windows)
        {
            driver.switchTo().window(w);

            if(driver.getTitle().contains("Facebook"))
            {
                driver.findElement(By.linkText("Create new account")).click();
            }

            if(driver.getTitle().contains("Twitter") || driver.getTitle().contains("X"))
            {
                driver.findElement(By.xpath("//span[text()='Create account']")).click();
            }
        }

     
        driver.switchTo().window(parent);

      
        driver.findElement(By.linkText("Log out")).click();

       
        for(String w : driver.getWindowHandles())
        {
            if(!w.equals(parent))
            {
                driver.switchTo().window(w);
                driver.close();
            }
        }

        driver.switchTo().window(parent);
    }
}]


