package Basic;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderAndDDT {
	@DataProvider(name="dwslogin")
	public Object[][] sender()throws EncryptedDocumentException ,IOException{
		Object[][]obj=new Object[3][2];
		FileInputStream fis=new FileInputStream("C:\\SeleniumFile\\dwsLogin.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Sheet1");
		int row=sh.getPhysicalNumberOfRows();
		int colom=sh.getRow(0).getPhysicalNumberOfCells();
		obj[0][0]=sh.getRow(0).getCell(0).toString();
		obj[0][1]=sh.getRow(0).getCell(1).toString();
		obj[1][0]=sh.getRow(1).getCell(0).toString();
		obj[1][1]=sh.getRow(1).getCell(1).toString();
		obj[2][0]=sh.getRow(2).getCell(0).toString();
		obj[2][1]=sh.getRow(2).getCell(1).toString();
		for(int i=0;i<row;i++) {
			for(int j=0;i<colom;j++) {
				obj[i][j]=sh.getRow(i).getCell(j).toString();
			}
		}
		return obj;
		
	}
	@Test(dataProvider="dwslogin")
	
	public void reciever(String username,String password)throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("admin02@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("Admin02");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(2000);
		driver.close();
	}
	
	}
	

