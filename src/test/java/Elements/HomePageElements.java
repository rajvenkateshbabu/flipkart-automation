package Elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePageElements {

    
    @FindBy(xpath = "//button[contains(@class,'_2KpZ6l') and contains(@class,'_2doB4z')]")
    public WebElement closePopup;

    
    @FindBy(name = "q")
    public WebElement searchBox;

    
    @FindBy(xpath = "//button[@type='submit']")
    public WebElement searchButton;

    
    @FindBy(xpath = "(//div[@data-id])[1]//a")
    public WebElement firstProduct;

    
    @FindBy(xpath = "//button[normalize-space()='Buy Now' or normalize-space()='BUY NOW']")
    public WebElement buyNowBtn;
}


