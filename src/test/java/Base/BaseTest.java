package Base;

import Pages.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    public WebDriver driver;

    public HomePage homePage;
    public AddRemoveElementsPage addRemoveElementsPage;
    public RedirectLinkPage redirectLinkPage;
    public StatusCodesPage statusCodesPage;
    public DescriptionStatusCodePage descriptionStatusCodePage;

    @BeforeClass
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();


        homePage = new HomePage(driver);
        addRemoveElementsPage = new AddRemoveElementsPage(driver);
        redirectLinkPage = new RedirectLinkPage(driver);
        statusCodesPage = new StatusCodesPage(driver);
        descriptionStatusCodePage = new DescriptionStatusCodePage(driver);

    }

    @AfterClass
    public void tearDown(){
        //driver.quit();
    }

}
