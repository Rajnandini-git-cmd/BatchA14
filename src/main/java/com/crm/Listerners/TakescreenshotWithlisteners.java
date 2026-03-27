package com.crm.Listerners;

import java.io.File;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TakescreenshotWithlisteners extends DwsLogin implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
	 System.out.println("onTeststart");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
	System.out.println("OnTestSuccess");	
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("OnTestFailure");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		try {
			Thread.sleep(1000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("onTestFailure");
		TakeScreenshot ts=(TakeScreenshot)driver;
		String date=LocalDateTime.now().toString().replaceAll(":", "-");
		File from=ts.getScreenshotAs(OutputType.FILE);
		File to=new File(".\\src\\test\\resources\\screenShot\\TestCase"+date+".png");
		try {
			FileHandler.copy(from, to);
			Thread.sleep(1000);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestContext context) {
		System.out.println("onStart");
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("onStart");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("onFinish");
	}
	
		
				
		}
	
}
