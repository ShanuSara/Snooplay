package PagePkg;

import org.openqa.selenium.Keys;  
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SearchPage {

    WebDriver driver;
    WebDriverWait wait;

    // Input field for entering search keyword
    @FindBy(xpath = "//input[@placeholder='Search for toys, games & more']")
    WebElement SearchInput;
    
    @FindBy(xpath="//*[@id=\"searchModal\"]/div/div[2]/div[1]/div[2]/div[2]/div[1]/div[2]/span")
    WebElement SortDropdown;

    // Price Low → High option
    @FindBy(xpath="//*[@id=\"searchModal\"]/div/div[2]/div[1]/div[2]/div[2]/div[1]/div[2]/div/div/span/ul/li[4]/span")
    WebElement LowToHigh;
    
    //Filter
    @FindBy(xpath="//*[@id=\"searchModal\"]/div/div[2]/div[1]/div[2]/div[1]/div/div/div[2]/div/ul/li[1]/div/label/span")
    WebElement Price;
    
    public SearchPage(WebDriver driver) 
    {
        this.driver = driver;
        PageFactory.initElements(driver,this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void searchProduct(String product) 
    {
        wait.until(ExpectedConditions.visibilityOf(SearchInput)).sendKeys(product + Keys.ENTER);
    }
    
    public void sortPriceLowToHigh() 
    {
        wait.until(ExpectedConditions.elementToBeClickable(SortDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(LowToHigh)).click();
    }
    
    public void filter()
    {
    	wait.until(ExpectedConditions.elementToBeClickable(Price)).click();
    }
}
