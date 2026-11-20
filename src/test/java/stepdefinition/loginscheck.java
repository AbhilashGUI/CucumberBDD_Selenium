package stepdefinition;

import Pages.POM.Dashboard_page;
import Pages.POM.Login_Page;
import Utils.PropertyReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;


public class loginscheck {

    private Login_Page loginPage;
    private Dashboard_page dashboardPage;

    @Given("I am on the vwo login page")
    public void loginpage() {
        loginPage = new Login_Page();
        loginPage.openloginpage(PropertyReader.readkey("url"));

    }

    @When("I login with valid credentials")
    public void loginwithvalidcredentials() {


        dashboardPage = loginPage.login(
                PropertyReader.readkey("username"),
                PropertyReader.readkey("password")
        );
    }


    @Then("I should be redirected to dashboard")
    public void redirecttodashboard() {
        Assertions.assertThat(dashboardPage).isNotNull();
    }

    @Then("I should see the expected workspace name")
    public void expectedworkspacename() {

        String actualworkspacename = dashboardPage.getLoggedInUsername();

        Assertions.assertThat(actualworkspacename).isEqualTo(PropertyReader.readkey("expected_username"));
    }

    @When("I login with invalid password")
    public void invalidpassword() {
        loginPage.withinvalidcredentials(PropertyReader.readkey("username"), "invalidpassword123");
    }

    @Then("I should see the appropriate error message")
    public void errormessage() {

        String actualmessage = loginPage.geterrormessage();

        Assertions.assertThat(actualmessage)
                .isNotNull()
                .contains(PropertyReader.readkey("error_message"));
    }
}