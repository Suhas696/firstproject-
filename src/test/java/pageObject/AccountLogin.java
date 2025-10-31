package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountLogin extends BasePage {
	public AccountLogin(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	@FindBy(xpath="//input[@id='Email'] ")WebElement	EmailId;
	@FindBy(xpath=" //input[@id='Password'] ")WebElement	PWD;
	@FindBy(xpath="  //button[normalize-space()='Log in']")WebElement	LoginButton;
	
	public void setEmailID(String Ename) 
	{
	EmailId.sendKeys(Ename);
	}
	public void setPWD(String Pname) 
	{
	PWD.sendKeys(Pname);
	}
	public void clickLogin() 
	{
	LoginButton.click();;
	}
	
}
