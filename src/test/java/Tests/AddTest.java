package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AddTest extends BaseTest {

    @BeforeMethod
    public void PageSetUp(){
        driver.navigate().to("https://the-internet.herokuapp.com/");
    }

    @Test
    public void userCanAddRemoveElements(){
        homePage.clickOnAddRemoveElementsButton();
        addRemoveElementsPage.clickOnAddElementButton();
        Assert.assertTrue(addRemoveElementsPage.getDeleteElementButton().isDisplayed());
        addRemoveElementsPage.clickOnDeleteElementButton();
        Assert.assertTrue(addRemoveElementsPage.getAddElementButton().isDisplayed());
        boolean deletebuttonIsVisible = false;
        try{
            deletebuttonIsVisible = addRemoveElementsPage.getDeleteElementButton().isDisplayed();
        } catch (Exception e) {
        }
        Assert.assertFalse(deletebuttonIsVisible);

    }
}
