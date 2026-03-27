package com.crm.Listerners;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class DwsLogin {
	public static WebDriver driver=null;
	@BeforeClass
	public static void perCondition()throws InterruptedException{
		String browser="chrome";
		if(browser.equalsIgnoreCase(browser)) {
			driver=new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver=new EdgeDriver();
			
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver=new FirefoxDriver();
			
		}
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demowebshop.tricentis.com/");
		
	}
	@BeforeMethod
	public static void login() {
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("email")).sendKeys("raj@123gmail.com");
		driver.findElement(By.name("Password")).sendKeys("raj123");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
	}
	@AfterMethod
	public static void logout() {
		driver.findElement(By.linkText("Log out"))
	}
	
	

}
