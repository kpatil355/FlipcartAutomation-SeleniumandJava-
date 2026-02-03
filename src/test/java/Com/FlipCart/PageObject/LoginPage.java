package Com.FlipCart.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
	

	public LoginPage(WebDriver driver)
	{
		super(driver);
	}	
		

@FindBy(xpath="//input[@class='r4vIwl BV+Dqf']") @CacheLookup 
private WebElement txtMobileNumber;
@FindBy(xpath="//button[normalize-space()='Request OTP']") @CacheLookup 
private WebElement btnrequestOTP;
@FindBy(xpath="//a[normalize-space()='New to Flipkart? Create an account']") @CacheLookup 
private WebElement btnCreateAnAcc;
		
public void sendmobilenumber()
{
	txtMobileNumber.sendKeys("9403488933");
}

public void requestotp()
{
	btnrequestOTP.click();
}

public void CreateAnAcc()
{
	btnCreateAnAcc.click();
}

//		driver.findElement(By.xpath("//body"));
//		driver.findElement(By.xpath("//input[@placeholder='Username']"));
//		driver.findElement(By.xpath("//input[@placeholder='Password']"));
//		driver.findElement(By.xpath("//button[normalize-space()='Login']"));
//		
		//locators by selector hub
	
//driver.findElement(By.xpath("//input[@placeholder='Password']"));
//driver.findElement(By.xpath("//input[@placeholder='Username']"));
//driver.findElement(By.xpath("//button[normalize-space()='Login']"));
//driver.findElement(By.xpath("Element inside cross-origin iframe. Copy Selectors by right click on element or open iframe src url in new tab."));
//driver.findElement(By.xpath("Element inside cross-origin iframe. Copy Selectors by right click on element or open iframe src url in new tab."));
//driver.findElement(By.xpath("//img[@alt='company-branding']"));
//driver.findElement(By.xpath("//h5[normalize-space()='Login']"));

			
	}
	


