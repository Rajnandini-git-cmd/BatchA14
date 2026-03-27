package Basic;

import org.openqa.selenium.By;
import org.testng.annotations.Test;


public class TestCase2 {
	
      @Test
	public void tc_001() throws InterruptedException{
	driver.findElement(By.xpath("//a[contains(text(),'Digital downloads')]")).click();
	}

}
