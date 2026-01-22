package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AddRemoveElementsPage {

    WebDriver driver;

    public AddRemoveElementsPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getAddElementButton() {
        return driver.findElement(By.cssSelector("button[onclick='addElement()']"));
    }

    public WebElement getDeleteElementButton() {
        return driver.findElement(By.cssSelector("button[class='added-manually']"));
    }
    //----------------------------------------

    public void clickOnAddElementButton(){
        getAddElementButton().click();
    }

    public void clickOnDeleteElementButton(){
        getDeleteElementButton().click();
    }



}
