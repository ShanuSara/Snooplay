package basepkg;

import java.lang.reflect.Method;   
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import PagePkg.*;

public class BaseClass
{
    public static WebDriver driver;
    public RegisterPage Reg;
    public LoginPage Log;
    public MultipleUserLoginPage UserLog;
    
    @BeforeTest
    public void SetUp()
    {
        driver = new ChromeDriver();
        driver.get("https://snooplay.in/");
        driver.manage().window().maximize();
    }

    @BeforeMethod
    public void mthd(Method method)
    {
        Reg = new RegisterPage(driver);
    	Log = new LoginPage(driver);
    	UserLog = new MultipleUserLoginPage(driver);
    }

    
	@AfterTest
    public void TearDown()
    {
        driver.quit();
    }
}


