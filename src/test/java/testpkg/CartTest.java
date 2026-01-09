package testpkg;

import org.testng.annotations.Test; 

import basepkg.BaseClass;
import PagePkg.*;

public class CartTest extends BaseClass
{
	@Test
	public void CartTest() throws Exception
	{
        // Create SearchPage object
        CartPage cp = new CartPage(driver);
        
        cp.AddToCart();
        Thread.sleep(3000);
                
        cp.Screenshot();
        Thread.sleep(2000);     
	}
}
