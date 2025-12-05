package steps;

import Base.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.en.*;
import pages.HomePage;
	
public class StepDefinition extends BaseClass {

    HomePage home;

    @Given("User opens Flipkart")
    public void user_opens_flipkart() {
        launchBrowser();
        home = new HomePage(driver);
        home.openFlipkart();
    }

    @When("User searches for {string}")
    public void user_searches_for(String product) {
        home.searchProduct(product);
    }

    @When("User selects first product and clicks Buy Now")
    public void user_select_first_and_buy() throws InterruptedException {
        home.selectFirstProduct();
        home.clickBuyNow();
        Thread.sleep(2000);
    }
    @After
    public void tearDown() {
        quitBrowser();
    }
}
