package testpkg;

import org.testng.annotations.Test;  

import basepkg.BaseClass;
import PagePkg.*;

public class WishlistTest extends BaseClass
{
	@Test
	public void WishlistTest() throws Exception
	{
        WishlistPage wp = new WishlistPage(driver);
        
        // Add first product
        wp.selectFirstProduct();
        Thread.sleep(3000);
        
        wp.WishlistClick();
        Thread.sleep(3000);
        
        wp.AccountClick();
        Thread.sleep(2000);
        
        wp.ViewList();
        Thread.sleep(2000);
	}
}
