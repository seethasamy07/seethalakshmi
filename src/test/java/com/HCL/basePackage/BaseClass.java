package com.HCL.basePackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class BaseClass {
	public static WebDriver driver;
	public static TakesScreenshot tk;
public static void lunchbrowser() {
    driver=new ChromeDriver();
	driver.manage().window().maximize();
}
public static void loadUrl(String url) {
	driver.get(url);
}
public static  WebElement searchElementId(String id) {
	WebElement element = driver.findElement(By.id(id));
	return element;
}
public static  WebElement searchElementname(String name) {
	WebElement element = driver.findElement(By.name(name));
	return element;
}
public static  WebElement searchElementClassName(String classname) {
	WebElement element = driver.findElement(By.className(classname));
	return element;
}
public static  WebElement searchElementTageName(String tagname) {
	WebElement element = driver.findElement(By.tagName(tagname));
	return element;
}
public static  WebElement searchElementCssSelector(String cssselector) {
	WebElement element = driver.findElement(By.cssSelector(cssselector));
	return element;
}
public static  WebElement searchElementxpath(String xpath) {
	WebElement element = driver.findElement(By.xpath(xpath));
	return element;
}
public static  WebElement searchElementLinkText(String linktest) {
	WebElement element = driver.findElement(By.linkText(linktest));
	return element;
}
public static  WebElement searchElementpartialLinkText(String partialLinkText) {
	WebElement element = driver.findElement(By.partialLinkText(partialLinkText));
	return element;
}
public static void select(String dropdownXpath, int index) {
    WebElement location = driver.findElement(By.xpath(dropdownXpath));
    Select select = new Select(location);
    select.selectByIndex(index);
}
public static void takeScreenshot(String name) throws IOException {
	TakesScreenshot tk = (TakesScreenshot) driver;
	File source = tk.getScreenshotAs(OutputType.FILE);
	File destination = new File("C:\\Users\\DELL\\Pictures\\Screenshots\\"+name+".jpg");
	FileUtils.copyFile(source,destination);
}
public static String getPropertyValue(String key) throws IOException {
    File file = new File("C:\\Users\\DELL\\eclipse-workspace\\Maven Project\\WebAutomation\\src\\test\\resources\\Detalis\\Credentials.properties");
    FileInputStream fis = new FileInputStream(file);
    Properties prop = new Properties();
    prop.load(fis); 
    String property = prop.getProperty(key);
    return property;
}
public static void close() {
	driver.close();
}

}
