package extentioSprakReporting.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class GooglePage {


    WebDriver driver;

    public GooglePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

   

	// Page Elements
    @FindBy(name = "q")
    WebElement searchBox;

    // Page Actions
    public void openGoogle() {
        driver.get("https://www.google.com");
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public void search(String text) {
        searchBox.sendKeys(text);
    }
	

}
