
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
                PropertyReader.readkey("valid_username"),
                PropertyReader.readkey("valid_password")
        );
    }

    @Then("I should be redirected to dashboard")
    public void redirecttodashboard() {

        Assertions.assertThat(dashboardPage)
                .as("Dashboard should be created after successful login")
                .isNotNull();

        String actualWorkspace = dashboardPage.getLoggedInUsername();

        Assertions.assertThat(actualWorkspace)
                .as("Expected dashboard workspace to be displayed")
                .isNotBlank();
    }

    @Then("I should see the expected workspace name")
    public void expectedworkspacename() {

        String actualWorkspace = dashboardPage.getLoggedInUsername();

        Assertions.assertThat(actualWorkspace)
                .isEqualTo(PropertyReader.readkey("expected_username"));
    }


    @When("I login with invalid password")
    public void invalidpassword() {

        loginPage.withinvalidcredentials(
                PropertyReader.readkey("valid_username"),
                PropertyReader.readkey("invalid_password")
        );
    }
    @When("I login with invalid username")
        public void invalidusername()
        {
            loginPage.withinvalidcredentials(
                    PropertyReader.readkey("invalid_username"),
                    PropertyReader.readkey("invalid_password")

            );
        }
    @Then("I should remain on the login page")
    public void verifyloginpage() {

        Assertions.assertThat(loginPage.isLoginPageDisplayed())
                .as("User should remain on login page after invalid login")
                .isTrue();
    }

    @Then("I should see the appropriate error message")
    public void errormessage() {

        String actualMessage = loginPage.geterrormessage();

        Assertions.assertThat(actualMessage)
                .isNotNull()
                .contains(PropertyReader.readkey("error_message"));
    }
}
