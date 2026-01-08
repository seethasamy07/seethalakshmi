package com.Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.HCL.basePackage.BaseClass;

public class WithPageFactory extends BaseClass {
//	public WithPageFactory() {
//		PageFactory.initElements(driver, this);
//	}
//	
//@FindBy(id="twotabsearchtextbox")
//public WebElement searchbox;
//
//@FindBy(xpath="//input[@type='submit']")
//public WebElement searchBtn;
	
	public WebElement searchbox=driver.findElement(By.id("twotabsearchtextbox"));
	public WebElement searchBtn=driver.findElement(By.xpath("//input[@type='submit']"));
	public WebElement validation=driver.findElement(By.xpath("//span[@class=\"a-color-state a-text-bold\"]"));
	public static String SearchBtn="Submit";//id
}
