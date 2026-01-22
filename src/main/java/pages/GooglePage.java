package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GooglePage {

    WebDriver driver;

    By searchBox = By.name("q");

    public GooglePage(WebDriver driver) {
        this.driver = driver;
    }

    public void openGoogle() {
        driver.get("https://www.google.com");
    }

    public void searchAjio() {
        driver.findElement(searchBox).sendKeys("ajio\n");
    }

    public void openAjioLink() {
        driver.findElement(By.xpath("//h3[contains(text(),'AJIO')]")).click();
    }
}