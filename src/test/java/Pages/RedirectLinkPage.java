package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RedirectLinkPage {

    WebDriver driver;

    public RedirectLinkPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getHereLinkTekst() {
        return driver.findElement(By.id("redirect"));
    }


    //---------------------------------------

    public void ClickOnHereLinkTekst(){
        getHereLinkTekst().click();
    }






}

