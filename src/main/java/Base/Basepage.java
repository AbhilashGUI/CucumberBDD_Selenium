package Base;

import Driver.DriverManagerThreadLocal;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Basepage {

    protected WebDriverWait wait;

    public Basepage() {
       WebDriver driver = DriverManagerThreadLocal.getDriver();

       if (driver == null)
       {
           throw new IllegalStateException("WebDriver is not initialized. " +
                   "Initialize the browser before creating Page Objects.");
       }

       wait=new WebDriverWait(driver,Duration.ofSeconds(15));
    }


    protected WebElement waitforvisibiltily(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitforpresence(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    protected void enterinput(By locator, String value) {
        WebElement element = waitforvisibiltily(locator);
        element.clear();
        element.sendKeys(value);
    }

    protected void clickelement(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }


    protected String GetElementText(By locator) {
        return waitforvisibiltily(locator).getText();

    }

}