package Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class CrossBrowserTesting {
	public static WebDriver driver=null;
	@Test
	public void main()throws InterruptedException{
		String browser="chrome";
		if(browser.equals("chrome")) {
			ChromeDriver driver=new ChromeDriver();
			
		}
		else if(browser.equals("edge")) {
			EdgeDriver driver=new EdgeDriver();
		}
		else if(browser.equals("firefox")) {
			FirefoxDriver driver=new FirefoxDriver();
		}
		driver.manage().window().maximize();
		Thread.sleep(1000);
		driver.get("https://demowebshop.tricentis.com/");
		
	}
	}


