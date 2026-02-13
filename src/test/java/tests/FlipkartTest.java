package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;
import pages.SearchResultsPage;

public class FlipkartTest extends BaseTest {

    @Test
    public void validateSearchAndFilter() throws InterruptedException {

        HomePage home = new HomePage(driver);
        home.closeLoginPopup();
        home.searchProduct("iPhone");

        Thread.sleep(3000); // simple wait (replace with explicit wait later)

        SearchResultsPage results = new SearchResultsPage(driver);
        results.applyLowToHighFilter();

        Thread.sleep(3000);

        String name = results.getFirstProductName();
        String price = results.getFirstProductPrice();

        System.out.println("First Product: " + name);
        System.out.println("Price: " + price);
    }
}
