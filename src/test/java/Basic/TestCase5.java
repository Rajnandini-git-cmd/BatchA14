package Basic;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

public class TestCase5 extends BaseClass {

    @Test
    public void socialMediaTest() throws InterruptedException {

      
        String url = driver.getCurrentUrl();
        if (url.contains("demowebshop")) {
            System.out.println("URL Verified");
        }

        
        driver.findElement(By.linkText("Log in")).click();
        driver.findElement(By.id("Email")).sendKeys("test@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("123456");
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

       
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,5000)");

       
        driver.findElement(By.xpath("//a[contains(@href,'facebook')]")).click();
        Thread.sleep(2000);

        driver.navigate().back();

        driver.findElement(By.xpath("//a[contains(@href,'twitter')]")).click();
        Thread.sleep(2000);

       
        driver.findElement(By.xpath("//span[text()='Create account']")).click();

    
        for (String id : driver.getWindowHandles()) {
            driver.switchTo().window(id);
        }

   
        driver.findElement(By.linkText("Log out")).click();

      
        driver.close();
    }
}



