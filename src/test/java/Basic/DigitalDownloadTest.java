package Basic;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class DigitalDownloadTest extends BaseClass2 {

@Test
public void productTest() throws InterruptedException {

    
    driver.findElement(By.linkText("Digital downloads")).click();

    Thread.sleep(2000);

   
    int i = 1;

    while(true)
    {
        try
        {
            driver.findElement(By.xpath("(//input[@value='Add to cart'])["+i+"]")).click();
            i++;
        }
        catch(Exception e)
        {
            break;
        }
    }

    
    driver.findElement(By.linkText("Shopping cart")).click();

    double maxPrice = 0;
    int index = 0;
    int j = 1;

    while(true)
    {
        try
        {
            String priceText = driver.findElement(
            By.xpath("(//span[@class='product-unit-price'])["+j+"]"))
            .getText().replace("$","");

            double price = Double.parseDouble(priceText);

            if(price > maxPrice)
            {
                maxPrice = price;
                index = j;
            }

            j++;
        }
        catch(Exception e)
        {
            break;
        }
    }

    System.out.println("Highest Price: " + maxPrice);

   
    driver.findElement(By.xpath("(//input[@name='removefromcart'])["+index+"]")).click();

    driver.findElement(By.name("updatecart")).click();

    System.out.println("Highest price product removed successfully");
}
}

