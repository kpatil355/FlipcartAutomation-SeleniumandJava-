package Com.FlipCart.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
		
	}

@FindBy(xpath="//a[normalize-space()='Login']") 
@CacheLookup 
WebElement btnlogin;
//@FindBy(xpath="//a[normalize-space()='Login']") @CacheLookup private WebElement login;
	

@FindBy(xpath="//a[@class='CDJO0-']//span[contains(text(),'Become a Seller')]") 
@CacheLookup 
private WebElement btnbecomeASeller;


@FindBy(xpath="//img[@alt='Dropdown with more help links']")
@CacheLookup 
private WebElement dropdownWithMoreHelpLinks;



public void clickonlogin()
{
	btnlogin.click();
}


public void clickbestseller()
{
	btnbecomeASeller.click();
	
}
public void clickdropdown()
{
	
}
}
