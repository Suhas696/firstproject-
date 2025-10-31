package testCases;








import org.testng.annotations.Test;

import pageObject.AccountLogin;
import pageObject.HomePage;
import pageObject.MyAccountPage;
import testBase.BaseClass;

public class TC_AccountLogin extends BaseClass {
	
	
@Test(groups={"Sanity","Master"})
public void LoginInfo() {

	HomePage hp=new HomePage(driver);
	
	hp.clickonLogin();
	
	
	AccountLogin log=new AccountLogin(driver);
	log.setEmailID(p.getProperty("email"));
	log.setPWD(p.getProperty("password"));
	log.clickLogin();
	MyAccountPage macc=new MyAccountPage(driver);
	macc.clickLogout();
	 
	

}
}


