package PagePkg;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;


public class LogoutPage 
{
	WebDriver driver;
	WebDriverWait wait;
	
	
	//Locating Account Icon
	@FindBy(xpath="//*[@id=\"SiteHeader\"]/div[1]/div[1]/div[3]/div/div/a[1]")
	WebElement AccountBtn;

	//Locating LogOut Btn
	@FindBy(xpath="//*[@id=\"/account/logout\"]/span[2]")
	WebElement LogOutBtn;

	
	public LogoutPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	    wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}
	
	public void AccountClick() {
        wait.until(ExpectedConditions.elementToBeClickable(AccountBtn));
        AccountBtn.click();
    }

    public void LogOutBtn() 
    {
        LogOutBtn.click();
    }
}
