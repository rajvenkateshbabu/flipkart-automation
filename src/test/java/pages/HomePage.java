package pages;

import Elements.HomePageElements;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;
    HomePageElements ele;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        this.ele = PageFactory.initElements(driver, HomePageElements.class);
    }

    public void openFlipkart() {
        driver.get("https://www.flipkart.com/");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(ele.closePopup)).click();
        } catch (Exception ignored) {}
    }

    public void searchProduct(String product) {
        wait.until(ExpectedConditions.visibilityOf(ele.searchBox)).sendKeys(product);
        ele.searchButton.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("(//div[@data-id])[1]")
        ));
    }

    public void selectFirstProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(ele.firstProduct)).click();

        for (String tab : driver.getWindowHandles()) {
            driver.switchTo().window(tab);
        }
    }

    public void clickBuyNow() {
        wait.until(ExpectedConditions.elementToBeClickable(ele.buyNowBtn)).click();
    }
}
