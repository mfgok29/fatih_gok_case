package insider.tests;

import insider.pages.CareersPage;
import insider.pages.InsiderHomePage;
import insider.pages.OpenPositionPage;
import insider.pages.QualityAssurancePage;
import insider.utilities.BrowserUtils;
import insider.utilities.ConfigurationReader;
import insider.utilities.Driver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Random;
import java.util.Set;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class InsiderTest extends TestBase{


    InsiderHomePage insiderHomePage = new InsiderHomePage();
    CareersPage careersPage =new CareersPage();
    QualityAssurancePage qualityAssurancePage = new QualityAssurancePage();
    OpenPositionPage openPositionPage = new OpenPositionPage();
    Actions action = new Actions(Driver.get());
    String expectedHomePageTitle = "#1 Leader in Individualized, Cross-Channel CX — Insider";
    String expectedCareersPageTitle = "Ready to disrupt? | Insider Careers";
    String expectedLocation = "Istanbul, Turkiye";
    String expectedDepartmentName = "Quality Assurance";
    String expectedLeverUrl = "https://jobs.lever.co/useinsider";

    @Test
    public void test() throws InterruptedException {
        String url = ConfigurationReader.get("insider_url");
        driver.get(url);

        //check insider home page
        Assert.assertEquals(driver.getTitle(),expectedHomePageTitle);

        BrowserUtils.waitForClickability(insiderHomePage.cookieAcceptButton);
        insiderHomePage.cookieAcceptButton.click();

        action.moveToElement(insiderHomePage.companyButton).perform();

        action.moveToElement(insiderHomePage.companyButton).perform();

        insiderHomePage.careersButton.click();

        //check career page
        Assert.assertEquals(driver.getTitle(), expectedCareersPageTitle);

        //check Locations
        action.moveToElement(careersPage.ourLocation).perform();
        assertTrue(careersPage.ourLocation.isDisplayed());

        //check teams
        action.moveToElement(careersPage.allTeamsBlocks).perform();
        assertTrue(careersPage.allTeamsBlocks.isDisplayed());

        //check Life at Insider
        action.moveToElement(careersPage.lifeAtInsider).perform();
        assertTrue(careersPage.lifeAtInsider.isDisplayed());

        driver.get(ConfigurationReader.get("qa_url"));

        BrowserUtils.waitForClickability(qualityAssurancePage.seeAllJobsButton);
        qualityAssurancePage.seeAllJobsButton.click();

        Select locationSelect = new Select(openPositionPage.locationDropdown);
        locationSelect.selectByVisibleText(expectedLocation);

        Select departmentSelect = new Select(openPositionPage.departmentDropdown);
        String actualDepartmentName = departmentSelect.getFirstSelectedOption().getText();

        //check department
        assertEquals(actualDepartmentName, expectedDepartmentName);

        Random random = new Random();
        int randomNumber = random.nextInt(openPositionPage.qualityAssuranceRole.size());
        action.moveToElement(openPositionPage.viewRoleButtons.get(randomNumber)).click().perform();

        Set<String> windowHandles = driver.getWindowHandles();
        driver.switchTo().window(windowHandles.toArray()[1].toString());

        //check lever page
        assertTrue(driver.getCurrentUrl().contains(expectedLeverUrl));

    }
}
