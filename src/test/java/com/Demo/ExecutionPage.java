package com.Demo;

import com.HCL.basePackage.BaseClass;

public class ExecutionPage {
public static void main(String[] args) throws InterruptedException {
	BaseClass.lunchbrowser();
	BaseClass.loadUrl("http://adactinhotelapp.com/");
	BaseClass.searchElementId("username").sendKeys("Punithag3");
	BaseClass.searchElementname("password").sendKeys("2XJ6NX");
	BaseClass.searchElementClassName("login_button").click();
	BaseClass.select("//select[@id=\"location\"]", 4);
	BaseClass.select("//select[@id=\"hotels\"]", 3);
	BaseClass.select("//select[@name=\"room_type\"]", 2);
	BaseClass.select("//select[@id=\"room_nos\"]", 1);
	Thread.sleep(2000);
	BaseClass.searchElementId("datepick_in").sendKeys("27.11.2015");
	Thread.sleep(4000);
	BaseClass.searchElementId("datepick_out").sendKeys("29.11.2015");
	BaseClass.select("//select[@name=\"adult_room\"]", 2);
	BaseClass.select("//select[@name=\"child_room\"]", 2);
	BaseClass.searchElementId("Submit").click();
	Thread.sleep(2000);
	BaseClass.close();
}
}
