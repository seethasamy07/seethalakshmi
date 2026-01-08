package com.Demo;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadProperty {
	
	public static void main(String[] args) throws IOException {
			File file = new File("C:\\Users\\DELL\\eclipse-workspace\\Maven Project\\WebAutomation\\src\\test\\resources\\Detalis\\Credentials.properties");
			FileInputStream fis = new FileInputStream(file);
			Properties prop = new Properties();
			prop.load(fis);
		    String property = prop.getProperty("Password");
			System.out.println(property);	
	}

}
