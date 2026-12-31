package Pages.POM;

import Base.Basepage;
import Driver.DriverManagerThreadLocal;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Login_Page extends Basepage {


    //pagelocators
    private final By username=By.id("login-username");
    private final By password=By.id("login-password");
    private final By siginbutton=By.id("js-login-btn");
    private final By errormessage=By.id("js-notification-box-msg");


    //page navigation
    public void openloginpage(String url)
    {
        DriverManagerThreadLocal.getDriver().get(url);
    }

    public Login_Page enterusername(String user)
    {
        enterinput(username,user);
        return this;

    }

    public Login_Page enterpassword(String pass)
    {
        enterinput(password,pass);
        return this;
    }

    public Login_Page clicksignin()
    {
        clickelement(siginbutton);
        return this;
    }

    public boolean isLoginPageDisplayed() {
        return waitforvisibiltily(username).isDisplayed()
                && waitforvisibiltily(password).isDisplayed();
    }
    public Dashboard_page login(String user, String pass)
    {
        enterusername(user);
        enterpassword(pass);
        clicksignin();
        return new Dashboard_page();
    }

    public Login_Page withinvalidcredentials(String user, String invalidpass)
    {
        enterusername(user);
        enterpassword(invalidpass);
        clicksignin();

        return this;
    }

    public String geterrormessage() {

        WebDriverWait wait = new WebDriverWait(
                DriverManagerThreadLocal.getDriver(),
                Duration.ofSeconds(15)
        );

        wait.until(ExpectedConditions.visibilityOfElementLocated(errormessage));

        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                errormessage, "Your email, password, IP address or location did not match"
        ));

        return DriverManagerThreadLocal.getDriver()
                .findElement(errormessage)
                .getText()
                .trim();
    }

}
