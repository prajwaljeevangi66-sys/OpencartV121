package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	
	}
	
@FindBy(xpath="//input[@id='input-username']")
WebElement txtUsername;
	
@FindBy(xpath="//input[@id='input-firstname']")
WebElement txtFirststname;
	
@FindBy(xpath="//input[@id='input-lastname']")
WebElement txtLaststname;
	
	
@FindBy(xpath="//input[@id='input-email']")
WebElement txtEmailname;
	
	
@FindBy(xpath="//input[@id='input-password']")
WebElement txtPassword;
	
@FindBy(xpath="@FindBy(xpath=\"//input[@id='input-password']\")\r\n"
			+ "	WebElement txtPassword;")
WebElement clckButton;

public void setUsername(String uname) {
	txtUsername.sendKeys(uname);
	
}

public void setfirstname(String fname) {
	txtFirststname.sendKeys(fname);
	
	
}

public void setLaststname(String lname) {
	 txtLaststname.sendKeys(lname);
	
	
}

public void setEmailname(String Ename) {
	txtEmailname.sendKeys(Ename);
	
	
}

public void settxtPassword(String pname) {
	txtPassword.sendKeys(pname);
	
	
}

public void setbutton() {
	clckButton.click();
	
	
}



	
	
	
	
	
	
	
	

	

}
