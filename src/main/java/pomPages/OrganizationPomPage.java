package pomPages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.ActionsClassUtilities;
import utils.SelectClassUtilities;

public class OrganizationPomPage {

	public WebDriver driver;
	private ActionsClassUtilities action = null;
	
//	Declare
	@FindBy(xpath = "//a//img[@title = 'Create Organization...']/..")
	private WebElement createOrgBtn;
	
	@FindBy(xpath = "//a[@class=\"hdrLink\" and text() = 'Organizations']")
	private WebElement orgPageHeader;
	
//	initialize
	public OrganizationPomPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		action = new ActionsClassUtilities(driver);
	}
	
//	utilize
	public WebElement getCreateOrgBtn() {
		return createOrgBtn;
	}
	
	public String getOrgHeader() {
		return orgPageHeader.getText();
	}
	
	public void clickCreateNewOrganization() {
		action.performMouseClickAction(getCreateOrgBtn());
	}

}
