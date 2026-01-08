package com.HCL.pageExecution;

import java.io.IOException;

import org.openqa.selenium.TakesScreenshot;

import com.HCL.basePackage.BaseClass;
import com.HCL.pageFactory.LoginPage;

public class LoginPageExecution {
	public static void main(String[] args) throws InterruptedException, IOException {
		
		BaseClass.lunchbrowser();
		LoginPage lp=new LoginPage();
		BaseClass.loadUrl(lp.adactinUrl);
		BaseClass.searchElementId(lp.adactinUsername).sendKeys(BaseClass.getPropertyValue("Username"));
		BaseClass.searchElementname(lp.adactinPassword).sendKeys(BaseClass.getPropertyValue("Password"));
		BaseClass.searchElementClassName(lp.loginbtn).click();
		BaseClass.select(lp.dropdownlocation, 4);
		BaseClass.select(lp.dropdownhotels, 3);
		BaseClass.select(lp.dropdownRoomType, 2);
		BaseClass.select(lp.dropdownNoOfRoom, 2);
		BaseClass.searchElementId(lp.CheckInDate).sendKeys(BaseClass.getPropertyValue("CheckinDate"));
		//Thread.sleep(4000);
		BaseClass.searchElementId(lp.CheckOutDate).sendKeys(BaseClass.getPropertyValue("CheckOutDate"));
		BaseClass.select(lp.dropdownAdultsRoom, 2);
		BaseClass.select(lp.dropdownChildrenRoom, 2);
		BaseClass.takeScreenshot("Booking Page");
		BaseClass.searchElementId(lp.SearchBtn).click();
		Thread.sleep(2000);
		BaseClass.close();
	}
}
