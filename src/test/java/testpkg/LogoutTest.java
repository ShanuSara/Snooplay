package testpkg;

import org.testng.annotations.Test;  

import basepkg.BaseClass;
import PagePkg.*;

public class LogoutTest extends BaseClass
{
	@Test
	public void LogoutTest() throws Exception
	{
        LogoutPage Logout = new LogoutPage(driver);
        
        Logout.AccountClick();
        Thread.sleep(2000);
        
        Logout.LogOutBtn();
        Thread.sleep(2000);
	}
} 
