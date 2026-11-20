package hooks;

import Driver.DriverManagerThreadLocal;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hooks1 {


    @Before
    public void setup()
    {
        DriverManagerThreadLocal.init();
    }

    @After
    public void teardown()
    {
        DriverManagerThreadLocal.down();
    }
}
