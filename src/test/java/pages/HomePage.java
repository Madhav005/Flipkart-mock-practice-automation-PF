package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    WebDriver driver;

    @FindBy(name = "q")
    WebElement searchBox;

    @FindBy(xpath = "//button[contains(text(),'✕')]")
    WebElement closePopup;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void closeLoginPopup() {
        try {
            closePopup.click();
        } catch (Exception e) {
            // popup not present
        }
    }

    public void searchProduct(String product) {
        searchBox.sendKeys(product);
        searchBox.sendKeys(Keys.ENTER);
    }
}
