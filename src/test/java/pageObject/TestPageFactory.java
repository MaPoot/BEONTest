package pageObject;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TestPageFactory extends PageObject {
    @FindBy(xpath = "//textarea[@aria-label='Search' or @aria-label='Buscar']")
    private WebElement searchBar;

    @FindBy(id = "username")
    private WebElement userName;

    @FindBy(id = "password")
    private WebElement password;

    @FindBy(id = "submit")
    private WebElement submit;

    public TestPageFactory() {
        PageFactory.initElements(getDriver(), this);
    }

    public void typeInSearchBar(String searchText) {
        searchBar.click();
        searchBar.sendKeys(searchText);
        searchBar.sendKeys(Keys.ENTER);
    }

    public void typeUserName(String userName) {
        this.userName.sendKeys(userName);
    }

    public void typePassword(String password) {
        this.password.sendKeys(password);
    }

    public void clickSubmit() {
        submit.click();
    }
}
