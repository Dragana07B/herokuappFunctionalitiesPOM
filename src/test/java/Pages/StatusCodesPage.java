package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class StatusCodesPage {

    WebDriver driver;


    public StatusCodesPage(WebDriver driver) {
        this.driver = driver;
    }


    public WebElement getStatusCode200() {
        return driver.findElement(By.linkText("200"));
    }

    public WebElement getStatusCode301() {
        return driver.findElement(By.linkText("301"));
    }

    public WebElement getStatusCode404() {
        return driver.findElement(By.linkText("404"));
    }

    public WebElement getStatusCode500() {
        return driver.findElement(By.linkText("500"));
    }



    //----------------------------------------------

    public void clickOnStatusCode200(){
        getStatusCode200().click();
    }
    public void clickOnStatusCode301(){
        getStatusCode301().click();
    }
    public void clickOnStatusCode404(){
        getStatusCode404().click();
    }
    public void clickOnStatusCode500(){
        getStatusCode500().click();
    }


}
