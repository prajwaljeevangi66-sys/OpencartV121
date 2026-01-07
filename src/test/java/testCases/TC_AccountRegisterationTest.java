package testCases;

import org.testng.annotations.Test;

import pageObject.AccountRegistrationPage;
import pageObject.HomePage;

public class TC_AccountRegisterationTest extends BaseClass {
	
	
	
	@Test
	public void verify_account_registration() {
		
		HomePage hu = new HomePage(driver);
		hu.clickRegister();
		
		AccountRegistrationPage repage = new AccountRegistrationPage(driver);
		repage.setUsername("Prajwal");
		 repage.setfirstname("Mj");
		 repage.setLaststname("Jeevangi");
		 repage.setEmailname("ig");
		 repage.settxtPassword("86976");
		 repage.setbutton();
		 
		
		
		
	}

}
