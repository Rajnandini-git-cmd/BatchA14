package Basic;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GiftCardTest extends BaseClass {

    @Test
    public void giftCardTest() throws InterruptedException {

    
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("demowebshop"));
        System.out.println("URL Verified");

  
        driver.findElement(By.linkText("Log in")).click();

        
        driver.findElement(By.id("Email")).sendKeys("test123@gmail.com");

      
        driver.findElement(By.id("Password")).sendKeys("123456");

        
        driver.findElement(By.xpath("//input[@value='Log in']")).click();

        System.out.println("Login Successful");

        Thread.sleep(2000);

      
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");

        Thread.sleep(2000);

    
        driver.findElement(By.linkText("$25 Virtual Gift Card")).click();

        Thread.sleep(2000);

   
        driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Raj");

        
        driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("raj@gmail.com");

   
        driver.findElement(By.id("giftcard_2_SenderName")).sendKeys("Riya");

     
        driver.findElement(By.id("giftcard_2_SenderEmail")).sendKeys("riya@gmail.com");

       
        driver.findElement(By.id("addtocart_2_EnteredQuantity")).clear();
        driver.findElement(By.id("addtocart_2_EnteredQuantity")).sendKeys("2");

       
        driver.findElement(By.id("add-to-cart-button-2")).click();

        Thread.sleep(2000);

      
        String message = driver.findElement(By.xpath("//p[@class='content']")).getText();

        Assert.assertTrue(message.contains("added"));

        System.out.println("Gift Card added successfully");

        Thread.sleep(2000);

       
        driver.findElement(By.linkText("Log out")).click();

        System.out.println("Logout Successful");
    }
}

