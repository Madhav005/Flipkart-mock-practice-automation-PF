package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchResultsPage {

    WebDriver driver;

    @FindBy(xpath = "//div[contains(text(),'Price -- Low to High')]")
    WebElement lowToHighFilter;

    @FindBy(xpath = "(//div[@class='jIjQ8S'])[1]")
    WebElement firstProductName;

    @FindBy(xpath = "(//div[contains(@class,'hZ3P6w')])[1]")
    WebElement firstProductPrice;

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void applyLowToHighFilter() {
        lowToHighFilter.click();
    }

    public String getFirstProductName() {
        return firstProductName.getText();
    }

    public String getFirstProductPrice() {
        return firstProductPrice.getText();
    }
}
