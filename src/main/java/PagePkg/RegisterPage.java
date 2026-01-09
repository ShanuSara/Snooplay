package PagePkg;

import org.openqa.selenium.*; 
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class RegisterPage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath="//*[@id=\"SiteHeader\"]/div[1]/div[1]/div[3]/div/div/a[1]")
    WebElement AccountBtn;
    
    @FindBy(xpath="//*[@id=\"customer_register_link\"]")
	WebElement CreateAtn;

    @FindBy(xpath="//*[@id=\"FirstName\"]")
	WebElement FirstName;

	@FindBy(xpath="//*[@id=\"LastName\"]")
	WebElement LastName;

	@FindBy(xpath="//*[@id=\"Email\"]")
	WebElement Email;

	@FindBy(xpath="//*[@id=\"CreatePassword\"]")
	WebElement Pswd;

	@FindBy(xpath="//*[@id=\"register-submit\"]")
	WebElement Register;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void AccountClick() {
        wait.until(ExpectedConditions.elementToBeClickable(AccountBtn));
        AccountBtn.click();
    }
    
    public void CreateAtnClick() {
        wait.until(ExpectedConditions.elementToBeClickable(CreateAtn));
        CreateAtn.click();
    }

    public void setValues(String FName,String LName,String EmailID,String pass) 
    {
    	FirstName.sendKeys(FName);
		LastName.sendKeys(LName);
		Email.sendKeys(EmailID);
		Pswd.sendKeys(pass);
    }

    public void RegisterClickButton() throws InterruptedException {
        try 
        {
            wait.until(ExpectedConditions.elementToBeClickable(Register)).click();
        } 
        catch (Exception e) 
        {
            // Scroll into view and click using JS
            ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", Register);
            Thread.sleep(700);
            ((JavascriptExecutor)driver).executeScript("arguments[0].click();", Register);
        }
    }
}
