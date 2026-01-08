package TestNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.HCL.basePackage.BaseClass;

public class SearchHotel extends BaseClass {
	public SearchHotel() {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//select[@name='location']")
	public WebElement dplocation;
	
	//public WebElement dplocation=driver.findElement(By.xpath("//select[@name='location']"));
	
	@FindBy(xpath="//option[text()='Hotel Hervey']")
	public WebElement hotel;
	
	@FindBy(xpath="//option[text()='Double']")
	public WebElement roomtype;
	
	@FindBy(xpath="(//option[text()='2 - Two'])[1]")
	public WebElement noofroom;
	
	@FindBy(xpath="[name=\"datepick_in\"]")
	public WebElement checkin;
	
	@FindBy(xpath="[name=\"datepick_out\"]")
	public WebElement checkout;
	
	@FindBy(xpath="(//option[text()='2 - Two'])[2]")
	public WebElement adults;
	
	@FindBy(xpath="(//option[text()='1 - One'])[3]")
	public WebElement children;
	
	@FindBy(id="Submit")
	public WebElement searchbtn;
}
