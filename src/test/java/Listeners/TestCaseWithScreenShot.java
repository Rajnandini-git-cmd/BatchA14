package Listeners;

import static org.testng.Assert.fail;

import org.testng.annotations.Test;

import Basic.DWSLogin;

public class TestCaseWithScreenShot extends DWSLogin {
@Test
public void main1() {
	System.out.println("I am main1");
}
@Test(priority=1)
public void main2() {
	System.out.println("I am main2");
	fail();
}
@Test(priority=2 ,dependsOnMethods="main2")

public void main3() {
	System.out.println("I am Main3");
}

}