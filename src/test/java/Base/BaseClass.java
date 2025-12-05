package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BaseClass {

    public static WebDriver driver;

    public void launchBrowser() {

        ChromeOptions options = new ChromeOptions();
       
        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    public void quitBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
