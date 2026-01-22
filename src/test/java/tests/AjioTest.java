package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.*;

import java.util.List;

public class AjioTest extends BaseTest {

    @Test
    public void ajioProductSearchTest() {

        GooglePage google = new GooglePage(driver);
        AjioHomePage home = new AjioHomePage(driver);
        AjioSearchPage search = new AjioSearchPage(driver);
        AjioProductPage product = new AjioProductPage(driver);

        test.info("Opening Google");
        google.openGoogle();

        test.info("Searching AJIO");
        google.searchAjio();
        google.openAjioLink();

        test.info("Allowing location");
        home.allowLocation();

        test.info("Searching T-shirt for men");
        home.searchProduct("tshirt for men");

        test.info("Applying Tshirt category filter");
        search.clickTshirtCategory();

        List<String> products = search.getAllProductNames();
        test.info("Total products found: " + products.size());

        test.info("Opening first product");
        search.openProductByIndex(0);

        String price = product.getProductPrice();
        test.pass("Product price captured: " + price);
    }
}