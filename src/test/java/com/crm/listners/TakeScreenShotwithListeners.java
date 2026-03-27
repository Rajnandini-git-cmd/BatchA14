 package com.crm.listners;

import java.io.File;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TakeScreenShotwithListeners extends DwsLogin implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("onTestStart");
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("onTestSuccess");
		
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("onTestFailure");
		
	}

	
	}
	TakeScreenshot ts=(TakeScreenshot)driver;
	String date=LocalDateTime.now().toString().replace(":","-");
	File from=ts.getScreenshotAs(OutputType.FILE);
	File to=new File(" ");
	try {
		FileHandler.copy(from,to);
		Thread.sleep(1000);
	}
	catch(Exception e) {
		e.printStackTrace();
	}

  @Override
   public void onTestSkipped(ITestResult result) {
	System.out.println("onTestSkipped");
}

    @Override
    public void onStart(ITestContext context) {
	System.out.println("onstart");
}

     @Override
    public void onFinish(ITestContext context) {
	System.out.println("onFinish");
	}
}
}

	
	


