package Basic;
import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NumberProgram {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        FileInputStream fis = new FileInputStream("C:\\TestData\\numbers.xlsx");

        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Demo");

        int rows = sh.getLastRowNum();

        for(int i=1;i<=rows;i++)
        {
            int num = (int) sh.getRow(i).getCell(0).getNumericCellValue();

           
            if(num % 2 == 0)
            {
                System.out.println(num + " is Even");
            }
            else
            {
                System.out.println(num + " is Odd");
            }

           
            int count = 0;

            for(int j=1;j<=num;j++)
            {
                if(num % j == 0)
                {
                    count++;
                }
            }

            if(count == 2)
            {
                System.out.println(num + " is Prime Number");
            }
        }

        driver.quit();
    }
}

