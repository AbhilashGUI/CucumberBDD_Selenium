package Pages.POM;

import Base.Basepage;
import org.openqa.selenium.By;

public class Dashboard_page extends Basepage {



    //<span class="shell-topbar__account-name notranslate ng-binding ellipsis" vwo-ellipsize="" data-qa="mugawogaku" aria-label="">Main Workspace</span>
    private final By UserNameOnDasboard=By.xpath("//span[@data-qa='mugawogaku']");

    //PageActions

    public String getLoggedInUsername()
    {
      return GetElementText(UserNameOnDasboard);
    }
}



