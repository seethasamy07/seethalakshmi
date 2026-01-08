package TestNg;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.HCL.basePackage.BaseClass;

public class PageExcution extends BaseClass {

	@Test(description = "checking for valid credentials", priority = -1, enabled = true)
	public void validLogincredentials() throws IOException {
		BaseClass.lunchbrowser();
		LoginPage lp = new LoginPage();
		BaseClass.loadUrl(BaseClass.getPropertyValue("adactinUrl"));
		lp.userName.sendKeys(BaseClass.getPropertyValue("Username"));
		lp.Password.sendKeys(BaseClass.getPropertyValue("Password"));
		lp.loginbtn.click();
		lp.validation.isDisplayed();
		BaseClass.close();
	}

	@Test(description = "checking for Invalid credentials", priority = 1, enabled = true)
	public void invalidLoginCredentials() throws IOException {
		BaseClass.lunchbrowser();
		BaseClass.loadUrl(BaseClass.getPropertyValue("adactinUrl"));
		LoginPage lp = new LoginPage();
		lp.userName.sendKeys(BaseClass.getPropertyValue("Username"));
		lp.Password.sendKeys(BaseClass.getPropertyValue("InvPwd"));
		lp.loginbtn.click();
		Assert.assertTrue(lp.errormsg.isDisplayed());
		BaseClass.close();
	}

	@Test
	public void validDetalis() throws IOException, InterruptedException {
		BaseClass.lunchbrowser();
		BaseClass.loadUrl(BaseClass.getPropertyValue("adactinUrl"));
		LoginPage lp = new LoginPage();
		lp.userName.sendKeys(BaseClass.getPropertyValue("Username"));
		lp.Password.sendKeys(BaseClass.getPropertyValue("Password"));
		lp.loginbtn.click();
		// BaseClass.loadUrl(BaseClass.getPropertyValue("adactinSearchHotelURL"));
//		WebElement dplocation=driver.findElement(By.xpath("//select[@name='location']"));	
//		Select select=new Select(dplocation);
//		select.selectByIndex(2);
		SearchHotel sh = new SearchHotel();
		Select select = new Select(sh.dplocation);
		select.selectByValue("London");
		Thread.sleep(2000);
		BaseClass.close();
	}

	@Test
	public void validLoginDetalis() throws IOException, InterruptedException {
		BaseClass.lunchbrowser();
		BaseClass.loadUrl(BaseClass.getPropertyValue("adactinUrl"));
		LoginPage lp = new LoginPage();
		lp.userName.sendKeys(BaseClass.getPropertyValue("Username"));
		lp.Password.sendKeys(BaseClass.getPropertyValue("Password"));
		lp.loginbtn.click();
		File file = new File("C:\\Users\\DELL\\Documents\\Username Password.xlsx");

	}
}
