package Basic;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Configruation {
	@AfterClass
	public void afterClass() {
		System.out.println("AfterClass");
	}
	@AfterTest
	public void afterTest() {
		System.out.println("AfterTest");
	}
	@AfterSuite
	public void aftersuite() {
		System.out.println("AfterSuite");
	}
	
	@Test
	public void test2() {
		System.out.println("test2");
	}
	@BeforeClass
	public void beforeClass() {
		System.out.println("BeforeClsss");
	}
	
	@Test
	public void test3() {
		System.out.println("test3");
	}
	@BeforeSuite
	public void beforeSuite() {
		System.out.println("BeforeSuite");
	}
	@Test
	public void test1() {
		System.out.println("test1");
	}
	@BeforeTest
	public void beforeTest() {
		System.out.println("BeforeTest");
	}
}
