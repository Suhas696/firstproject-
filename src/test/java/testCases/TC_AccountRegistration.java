package testCases;



import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.AccountRegistration;
import pageObject.HomePage;
import testBase.BaseClass;







public class TC_AccountRegistration  extends BaseClass {


	@Test(groups={"Regression","Master"})
	public void verify_account_registration() {

		HomePage hp=new HomePage(driver);
		hp.clickRegister();
	
		AccountRegistration reglink=new AccountRegistration(driver);
		
		reglink.clickRadio();
		reglink.setFirstname(randomString().toUpperCase());
		reglink.setLastname(randomString().toUpperCase());
		reglink.setEmail(randomString()+"@gmail.com");
		reglink.setCompany(randomString().toUpperCase());
		String password=randomAlphaNumeric() ;
		reglink.setPassword(password );
		reglink.setConformP(password );
		reglink.clickRegister();
	
		String confmsg=reglink.getConformationMsg();
Assert.assertEquals(confmsg, "Your registration completed");

	}
	
	}
	
