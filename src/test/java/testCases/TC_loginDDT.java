package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.AccountLogin;
import pageObject.HomePage;
import pageObject.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC_loginDDT extends BaseClass {
@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class,groups="Datadriven")
public void verify_loginDDT(String email ,String pwd , String exp) 
{
HomePage hp=new HomePage(driver);
	
	hp.clickonLogin();
	
	
	AccountLogin log=new AccountLogin(driver);
	log.setEmailID(email);
	log.setPWD(pwd);
	log.clickLogin();
	MyAccountPage macc=new MyAccountPage(driver);
	if(exp.equalsIgnoreCase("Valid")) 
	{
		macc.clickLogout();
		Assert.assertTrue(true);
		
	}
	else
	{
		Assert.assertTrue(false);
	}
	
	if(exp.equalsIgnoreCase("Invalid")) 
	{
		
		macc.clickLogout();
		Assert.assertTrue(false);
	}
	else
	{
		Assert.assertTrue(true);
	} 
}
}
