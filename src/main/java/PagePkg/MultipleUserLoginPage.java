package PagePkg;


import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.ExcelUtils;



public class MultipleUserLoginPage
{
	public WebDriver driver;

	
	//Locating email ID
	@FindBy(id = "CustomerEmail") 
	WebElement uName;

	//Locating password
	@FindBy(id = "CustomerPassword")
	WebElement pswd;

	//Locating Login Btn
	@FindBy(xpath="//*[@id=\"customer_login\"]/p[1]/button")
	WebElement LoginBtn;

	//Locating Error Msg
	@FindBy(xpath="//*[@id='customer_login']/div[1]/ul/li")
	WebElement IncorrectLogin;

		public MultipleUserLoginPage(WebDriver driver)
		{
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}

		//Specifying email and password
		public void setvalues(String uname,String pass) throws Exception
		{
			uName.sendKeys(uname);
			pswd.sendKeys(pass);
		}	

		//Clicking on Login Button
		public void ClickLoginBtn() throws Exception
		{
			Actions act=new Actions(driver);
			act.moveToElement(LoginBtn).click().perform();

			Thread.sleep(2000);

			//Error msg for incorrect login
			String LoginText=IncorrectLogin.getText();
			System.out.println("Text msg is : "+LoginText+"\n\n");

			if(IncorrectLogin.isDisplayed())
			{
				System.out.println("Login Failed...\n**********Please enter valid Email ID and Password**********");
			}
			else
			{
				System.out.println("Successful Login...");
			}
		}
}