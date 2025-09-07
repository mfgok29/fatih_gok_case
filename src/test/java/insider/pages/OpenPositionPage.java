package insider.pages;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


import java.util.List;

public class OpenPositionPage extends BasePage{




    @FindBy(id = "filter-by-location")
    public WebElement locationDropdown;

    @FindBy(id = "filter-by-department")
    public WebElement departmentDropdown;

    @FindBy(xpath = "//*[text()='View Role']")
    public List<WebElement> viewRoleButtons;

    @FindBy(xpath = "//*[@data-team='qualityassurance']")
    public List<WebElement> qualityAssuranceRole;
}
