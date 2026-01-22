package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RedirectLinkTest extends BaseTest {

    @BeforeMethod
    public void PageSetUp(){

        driver.navigate().to("https://the-internet.herokuapp.com/");
    }

    @Test
    public void userCanRedirectToAnotherPageWithClickOnRedirectLink(){
        homePage.clickOnRedirectLinkButton();
        Assert.assertTrue(redirectLinkPage.getHereLinkTekst().getText().contains("here"));
        String expectedURL = "https://the-internet.herokuapp.com/redirector";
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL);
        redirectLinkPage.ClickOnHereLinkTekst();
        Assert.assertTrue(driver.getCurrentUrl().equals("https://the-internet.herokuapp.com/status_codes"));
    }
}
