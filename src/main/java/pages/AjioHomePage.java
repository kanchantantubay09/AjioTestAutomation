package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AjioHomePage {

    WebDriver driver;

    By allowLocationBtn = By.xpath("//button[contains(text(),'Allow')]");
    By searchIcon = By.cssSelector("span.ic-search");
    By searchInput = By.name("searchVal");

    public AjioHomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void allowLocation() {
        try {
            driver.findElement(allowLocationBtn).click();
        } catch (Exception e) {
            System.out.println("Location popup not displayed");
        }
    }

    public void searchProduct(String product) {
        driver.findElement(searchIcon).click();
        driver.findElement(searchInput).sendKeys(product + "\n");
    }
}