package stepdefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pageObject.TestPageFactory;

import static net.serenitybdd.core.Serenity.getDriver;

public class StepDefinitionFirst {
    TestPageFactory testPageFactory = new TestPageFactory();
    @When("I navigate too {string}")
    public void iNavigateToo(String url) {
        // Write code here that turns the phrase above into concrete actions
        WebDriver driver = getDriver();

        driver.get(url);
        System.out.println(url);
    }

    @Then("user type on the search bar {string}")
    public void typeOnTheSearchBar(String searchText) {
        testPageFactory.typeInSearchBar(searchText);
    }

    @And("Sleep by {int}")
    public void sleepBy(int milliSeconds) throws InterruptedException {
        Thread.sleep(milliSeconds);
    }

    @Then("user type the username {string}")
    public void typeTheUsername(String username) {
        testPageFactory.typeUserName(username);
    }

    @Then("user type the password {string}")
    public void typeThePassword(String password) {
        testPageFactory.typePassword(password);
    }

    @Then("user click submit")
    public void clickSubmit() {
        testPageFactory.clickSubmit();
    }
}
