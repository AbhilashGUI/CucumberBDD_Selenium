package Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.util.Objects;

public class DriverManagerThreadLocal {

    private static final ThreadLocal<WebDriver> dr=new ThreadLocal<>();

    public static void setDriver(WebDriver driverref)
    {
        dr.set(driverref);
    }

    public static WebDriver getDriver()
    {
        return dr.get();
    }

    //unload
    public static void unload()
    {
        dr.remove();
    }

    public static void init()
    {
        if (Objects.isNull(DriverManagerThreadLocal.getDriver()))
        {
            EdgeOptions edgeOptions=new EdgeOptions();
            edgeOptions.addArguments("--guest");
            edgeOptions.addArguments("--remote-allow-origins=*");
            WebDriver driver=new EdgeDriver(edgeOptions);
            driver.manage().window().maximize();
            setDriver(driver);
        }
    }

    public static void down()
    {
        if (Objects.nonNull(DriverManagerThreadLocal.getDriver()))
        {
            getDriver().quit();
            unload();
        }
    }
}