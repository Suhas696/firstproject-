package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistration extends BasePage {

	public AccountRegistration(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	@FindBy(xpath="   //input[@id='gender-male']")WebElement	Rbutton;
	@FindBy(xpath="  //input[@id='FirstName']  ")WebElement txtFirstname	;
	@FindBy(xpath="  //input[@id='LastName'] ")WebElement txtLastname	;
	@FindBy(xpath=" //input[@id='Email']")WebElement txtEmail	;
	@FindBy(xpath="  //input[@id='Company'] ")WebElement txtCompany	;
	@FindBy(xpath="   //input[@id='Password'] ")WebElement txtPassword	;
	@FindBy(xpath="//input[@id='ConfirmPassword'] ")WebElement txtConformpwd	;
	@FindBy(xpath=" //button[@id='register-button'] ")WebElement regClick	;
	@FindBy(xpath="  //div[@class='result'] ")WebElement msgConformation	;
	public void clickRadio()
	{
	Rbutton.click();
	}	
	 
	public void setFirstname(String fname)
	{
	txtFirstname.sendKeys(fname);
	}	
	public void setLastname(String lname)
	{
	txtLastname.sendKeys(lname);
	}	
	public void setEmail(String Ename)
	{
	txtEmail.sendKeys(Ename);
	}	

	public void setCompany(String Cname)
	{
	txtCompany.sendKeys(Cname);
	}	

	public void setPassword(String Pname)
	{
	txtPassword.sendKeys(Pname);
	}	
	public void setConformP(String CPname)
	{
	txtConformpwd.sendKeys(CPname);
	}	

	public void clickRegister()
	{
	regClick.click();
	}	
	public String getConformationMsg()
	{
	try {
		return(msgConformation.getText());
	
	}catch(Exception e) {
		return(e.getMessage());
	}
	}	

}
