package pom;
DashBoard.java;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashBoard {

	@FindBy(xpath = "//button[@title='Assign Leave']")
	private WebElement assign;
	
	@FindBy(xpath ="//button[@title='Leave List']")
	private WebElement leaveList;
	
	@FindBy(xpath="//button[@title='Timesheets']")
	private WebElement timeSheets;
	
	
	@FindBy(xpath ="//button[@title='Apply Leave']")
	private WebElement applyLeave;
	
	@FindBy(xpath ="//button[@title='My Leave']")
	private WebElement myLeave;
	
	@FindBy(xpath ="//p[contains(text(),'(1) Pending Self Review')]")
	private WebElement review;
	
	@FindBy(xpath ="//p[contains(text(),'(1) Candidate to Interview')]")
	private WebElement interview;
	
	
	@FindBy(xpath ="//form")
	private WebElement form;
	
	
	public WebElement getLeaveList() {
		return leaveList;
	}

	public WebElement getMyLeave() {
		return myLeave;
	}

	public WebElement getReview() {
		return review;
	}

	public WebElement getInterview() {
		return interview;
	}


	public WebElement getAssign() {
		return assign;
	}

	public WebElement getTimeSheets() {
		return timeSheets;
	}

	public WebElement getApplyLeave() {
		return applyLeave;
	}

	
	public WebElement assign() {
		return assign;
	}
	
	public WebElement leaveList() {
		return leaveList;
	}
	
	
	public WebElement form() {
		return form;
	}
	
	public DashBoard(WebDriver driver){
		PageFactory.initElements(driver, this);
	}


}
