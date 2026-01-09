package testpkg;


import org.testng.annotations.Test; 

import basepkg.BaseClass;
import PagePkg.*;


public class LoginTest extends BaseClass
{
	@Test

	public void loginTest() throws Exception
	{
		Log.setValues("shanushibu99@gmail.com","Shanu@2026");
		Log.LoginBtn();
		Thread.sleep(3000);
	}
}

