package testpkg;



import org.testng.annotations.Test; 

import basepkg.BaseClass;
import PagePkg.*;


public class RegisterTest extends BaseClass
{	
	@Test
	public void RegisterTest() throws Exception
	{
		RegisterPage Reg = new RegisterPage(driver);
		
		Reg.AccountClick();
		Thread.sleep(2000);
		Reg.CreateAtnClick();
		Reg.setValues("Shanu", "Sara", "shanushibu99@gmail.com", "Shanu@2026");
		Thread.sleep(2000);
		Reg.RegisterClickButton();
	}
}