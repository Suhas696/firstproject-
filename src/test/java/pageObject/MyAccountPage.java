package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{
public MyAccountPage(WebDriver driver) {
	super(driver);
}

@FindBy(xpath="//a[normalize-space()='Log out'] ")WebElement lnkLogout;

	
public void clickLogout() 
{
	lnkLogout.click();
}
	
}


