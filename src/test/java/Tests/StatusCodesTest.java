package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class StatusCodesTest extends BaseTest {

    @BeforeMethod
    public void PageSetUp(){
        driver.navigate().to("https://the-internet.herokuapp.com/");
    }

    @Test
    public void userCanClickOnCodeAndBeRedirectedToDescriptionStatusCodePage(){
        homePage.clickOnStatusCodesButton();
        statusCodesPage.clickOnStatusCode200();
        Assert.assertTrue(driver.getCurrentUrl().contains("200"));
        descriptionStatusCodePage.clickOnHereTextLinkToGoBackToStatusCodePage();
        statusCodesPage.clickOnStatusCode301();
        Assert.assertTrue(driver.getCurrentUrl().contains("301"));
        descriptionStatusCodePage.clickOnHereTextLinkToGoBackToStatusCodePage();
        statusCodesPage.clickOnStatusCode404();
        Assert.assertTrue(driver.getCurrentUrl().contains("404"));
        descriptionStatusCodePage.clickOnHereTextLinkToGoBackToStatusCodePage();
        statusCodesPage.clickOnStatusCode500();
        Assert.assertTrue(driver.getCurrentUrl().contains("500"));
        descriptionStatusCodePage.clickOnHereTextLinkToGoBackToStatusCodePage();
        String expectedURL = "https://the-internet.herokuapp.com/status_codes";
        Assert.assertEquals(driver.getCurrentUrl(),expectedURL);
    }
}


