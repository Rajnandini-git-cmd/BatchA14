package Basic;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class DigitalDownloadDropdown extends BaseClass {

@Test
public void dropdownTest() {

   
    driver.findElement(By.linkText("Digital downloads")).click();

   
    WebElement sort = driver.findElement(By.id("products-orderby"));
    Select s = new Select(sort);

    for(int i=0; i<s.getOptions().size(); i++)
    {
        String text = s.getOptions().get(i).getText();
        System.out.println(text);
        s.selectByIndex(i);
    }

 
    WebElement view = driver.findElement(By.id("products-viewmode"));
    Select v = new Select(view);

    for(int i=0; i<v.getOptions().size(); i++)
    {
        String text = v.getOptions().get(i).getText();
        System.out.println(text);
        v.selectByIndex(i);
    }

 
    WebElement display = driver.findElement(By.id("products-pagesize"));
    Select d = new Select(display);

    for(int i=0; i<d.getOptions().size(); i++)
    {
        String text = d.getOptions().get(i).getText();
        System.out.println(text);
        d.selectByIndex(i);
    }
}
}
