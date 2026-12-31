
package hooks;

import Driver.DriverManagerThreadLocal;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class hooks {

    @Before
    public void setup() {
        DriverManagerThreadLocal.init();
    }

    @After
    public void teardown(Scenario scenario) {

        WebDriver driver = DriverManagerThreadLocal.getDriver();

        try {
            if (scenario.isFailed() && driver != null) {

                byte[] screenshot =
                        ((TakesScreenshot) driver)
                                .getScreenshotAs(OutputType.BYTES);

                scenario.attach(
                        screenshot,
                        "image/png",
                        "Failure Screenshot - " + scenario.getName()
                );

                System.out.println(
                        "Screenshot attached for: " + scenario.getName()
                );
            }

        } catch (Exception e) {

            System.err.println(
                    "Screenshot capture failed: " + e.getMessage()
            );

        } finally {
            DriverManagerThreadLocal.down();
        }
    }
}
