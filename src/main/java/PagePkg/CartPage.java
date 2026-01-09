package PagePkg;

import org.openqa.selenium.OutputType; 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;


public class CartPage {
	WebDriver driver;
    WebDriverWait wait;
  
    @FindBy(xpath="//*[@id=\"flits-theme-app-extension-root-element\"]/div[1]/div/div[2]/div[2]/div/div[3]/div[1]/div/div/div[2]/button[1]")
    WebElement Cart;
    
    @FindBy(xpath="//*[@id=\"PageContainer\"]/div")
    WebElement CartSS;
    
    public CartPage(WebDriver driver) 
    {
        this.driver = driver;
        PageFactory.initElements(driver,this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    
    public void AddToCart()
    {
    	wait.until(ExpectedConditions.elementToBeClickable(Cart)).click();
    }
    
    public void Screenshot() throws Exception
    {
    	File SS=CartSS.getScreenshotAs(OutputType.FILE);
    	FileHandler.copy(SS, new File("./Screenshot/CartSS.png"));
    	Thread.sleep(2000);
    }

//    public void increaseQuantity(int times) {
//        for(int i = 1; i < times; i++) {
//            wait.until(ExpectedConditions.elementToBeClickable(increaseQtyBtn)).click();
//        }
//    }
//
//    public void decreaseQuantity() {
//        wait.until(ExpectedConditions.elementToBeClickable(decreaseQtyBtn)).click();
//    }
}
