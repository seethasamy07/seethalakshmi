package com.Demo;

import org.junit.Assert;

import com.HCL.basePackage.BaseClass;

public class PageExecution {
public static void main(String[] args) {
	BaseClass.lunchbrowser();
	BaseClass.loadUrl("https://www.amazon.in/");
	WithPageFactory wpf=new WithPageFactory();
	wpf.searchbox.sendKeys("Laptop");
	wpf.searchBtn.click();
	Assert.assertTrue(true);
}
}
