package TestNg;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.HCL.basePackage.BaseClass;

public class LoginPage extends BaseClass {
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "username")
	public WebElement userName;

	@FindBy(id = "password")
	public WebElement Password;

	@FindBy(id = "login")
	public WebElement loginbtn;

	@FindBy(xpath = "//input[@value=\"Hello Punithag3!\"]")
	public WebElement validation;

	@FindBy(xpath = "//div[@class='auth_error']")
	public WebElement errormsg;
}
