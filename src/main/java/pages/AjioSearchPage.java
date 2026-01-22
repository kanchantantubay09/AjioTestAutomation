package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class AjioSearchPage {

    WebDriver driver;

    By tshirtCategory = By.xpath("//label[contains(text(),'Tshirts')]");
    By productList = By.cssSelector("div.item");

    public AjioSearchPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickTshirtCategory() {
        driver.findElement(tshirtCategory).click();
    }

    public List<String> getAllProductNames() {

        List<String> productNames = new ArrayList<>();
        List<WebElement> products = driver.findElements(productList);

        for (WebElement product : products) {
            productNames.add(product.getText());
        }
        return productNames;
    }

    public void openProductByIndex(int index) {
        driver.findElements(productList).get(index).click();
    }
}