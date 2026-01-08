package com.Demo;

import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.HCL.basePackage.BaseClass;
import com.HCL.pageFactory.LoginPage;

public class Junit {
	@Test
	public void validLoginPage() throws IOException {

		BaseClass.searchElementId(LoginPage.adactinUsername).sendKeys(BaseClass.getPropertyValue("Username"));
		BaseClass.searchElementname(LoginPage.adactinPassword).sendKeys(BaseClass.getPropertyValue("Password"));
		BaseClass.searchElementClassName(LoginPage.loginbtn).click();
	}

	@Test
	public void invalidLoginPage() throws IOException {
		LoginPage lp = new LoginPage();
		BaseClass.lunchbrowser();
		BaseClass.loadUrl(BaseClass.getPropertyValue("adactinUrl"));
		BaseClass.searchElementId(lp.adactinUsername).sendKeys(BaseClass.getPropertyValue("Username"));
		BaseClass.searchElementname(lp.adactinPassword).sendKeys(BaseClass.getPropertyValue("InvPwd"));
		BaseClass.searchElementClassName("login_button").click();
	}

	@Before
	public void BeforeMethod() throws IOException {
		BaseClass.lunchbrowser();
		BaseClass.loadUrl(BaseClass.getPropertyValue("adactinUrl"));
	}
}
