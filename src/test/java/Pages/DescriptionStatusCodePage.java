package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DescriptionStatusCodePage {

    WebDriver driver;

    public DescriptionStatusCodePage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getHereTextLink() {
        return driver.findElement(By.linkText("here"));
    }

    //----------------------------------------

    public void clickOnHereTextLinkToGoBackToStatusCodePage(){
        getHereTextLink().click();
    }


}
