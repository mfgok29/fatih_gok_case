package insider.pages;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class InsiderHomePage extends BasePage{


    @FindBy(id = "wt-cli-accept-all-btn")
    public WebElement cookieAcceptButton;

    @FindBy(xpath = "//a[contains(text(), 'Company')]")
    public WebElement companyButton;

    @FindBy(xpath = "//*[text()='Careers']")
    public WebElement careersButton;



}
