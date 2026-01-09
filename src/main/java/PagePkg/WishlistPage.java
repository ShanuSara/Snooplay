package PagePkg;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;


public class WishlistPage {
	WebDriver driver;
    WebDriverWait wait;
    
    @FindBy(xpath="//span[contains(text(),'Centy Pull Back Toy Chetak')]/ancestor::a")
    WebElement firstProduct;
    
    @FindBy(xpath = "//*[name()='svg' and ancestor::div[contains(@class,'flits-product-page-wishlist-button')]]")
    WebElement Wishlist;
    
    @FindBy(xpath="//*[@id=\"SiteHeader\"]/div[1]/div[1]/div[3]/div/div/a[1]")
    WebElement AccountBtn;
    
    @FindBy(xpath="//*[@id=\"wishlist\"]/span[2]")
    WebElement View;
    
    
    public WishlistPage(WebDriver driver) 
    {
        this.driver = driver;
        PageFactory.initElements(driver,this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void selectFirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(firstProduct)).click();
    }
    
    public void WishlistClick() {
        wait.until(ExpectedConditions.elementToBeClickable(Wishlist)).click();
    }
    
    public void AccountClick() {
        wait.until(ExpectedConditions.elementToBeClickable(AccountBtn));
        AccountBtn.click();
    }
    
    public void ViewList() {
        wait.until(ExpectedConditions.elementToBeClickable(View));
        View.click();
    }
 
}
