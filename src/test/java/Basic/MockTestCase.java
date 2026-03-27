package Basic;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class MockTestCase extends BaseClass1 {

    @Test(priority=1)
    public void verifyPage() {

        String url = driver.getCurrentUrl();

        if(url.contains("demowebshop"))
        {
            System.out.println("Page verified successfully");
        }
    }

    @Test(priority=2)
    public void login() {

        driver.findElement(By.linkText("Log in")).click();

        driver.findElement(By.id("Email")).sendKeys("test@gmail.com");
        driver.findElement(By.id("Password")).sendKeys("123456");

        driver.findElement(By.xpath("//input[@value='Log in']")).click();
    }

    @Test(priority=3)
    public void scrollDown() {

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,600)");
    }

    @Test(priority=4)
    public void clickSocialLinks() throws InterruptedException {

        List<WebElement> links = driver.findElements(By.xpath("//div[@class='column follow-us']//a"));

        for(WebElement link : links)
        {
            link.click();
            Thread.sleep(2000);
            driver.navigate().back();
        }
    }

    @Test(priority=5)
    public void facebookCreateAccount() throws InterruptedException {

        driver.findElement(By.xpath("//a[contains(@href,'facebook')]")).click();

        Thread.sleep(3000);

        for(String window : driver.getWindowHandles())
        {
            driver.switchTo().window(window);
        }

        driver.findElement(By.linkText("Create new account")).click();

        Thread.sleep(2000);

        driver.findElement(By.name("firstname")).sendKeys("Test");
        driver.findElement(By.name("lastname")).sendKeys("User");
        driver.findElement(By.name("reg_email__")).sendKeys("9876543210");
    }

    @Test(priority=6)
    public void logout() {

        driver.switchTo().defaultContent();
        driver.findElement(By.linkText("Log out")).click();
    }
}

