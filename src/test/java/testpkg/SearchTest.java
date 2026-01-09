package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import PagePkg.SearchPage;

public class SearchTest extends BaseClass {

    @Test
    public void searchTest() throws Exception {

        // Create SearchPage object
        SearchPage sp = new SearchPage(driver);

        sp.searchProduct("Centy Cars");
        Thread.sleep(2000);
        
        sp.filter();
        Thread.sleep(3000);
        
        sp.sortPriceLowToHigh();
        Thread.sleep(3000);
    }
}
