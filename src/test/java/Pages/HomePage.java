package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

    WebDriver driver;


    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getAddRemoveElementsButton() {
        return driver.findElement(By.linkText("Add/Remove Elements"));
    }


    public WebElement getRedirectLinkButton() {
        return driver.findElement(By.linkText("Redirect Link"));
    }

    public WebElement getStatusCodes() {
        return driver.findElement(By.linkText("Status Codes"));
    }

    //---------------------------------------

    public void clickOnAddRemoveElementsButton(){
        getAddRemoveElementsButton().click();
    }


    public void clickOnRedirectLinkButton(){
        getRedirectLinkButton().click();
    }

    public void clickOnStatusCodesButton(){
        getStatusCodes().click();
    }
}
