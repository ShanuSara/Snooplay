package PagePkg;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

import PagePkg.*;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(id = "CustomerEmail")
    WebElement Email;

    @FindBy(id = "CustomerPassword")
    WebElement Pswd;

    @FindBy(xpath="//*[@id=\"customer_login\"]/p[1]/button")
    WebElement LoginBtn;
    

    public LoginPage(WebDriver driver) 
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void setValues(String emailID,String Password) 
    {
        Email.sendKeys(emailID);
        Pswd.sendKeys(Password);
    }

    public void LoginBtn() 
    {
        LoginBtn.click();
    }
}
