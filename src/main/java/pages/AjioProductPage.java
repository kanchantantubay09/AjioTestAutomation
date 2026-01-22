package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AjioProductPage {

    WebDriver driver;

    By productPrice = By.cssSelector("span.price");

    public AjioProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getProductPrice() {
        return driver.findElement(productPrice).getText();
    }
}