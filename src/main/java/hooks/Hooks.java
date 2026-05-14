package hooks;

import base.baseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends baseClass {

    @Before
    public void setup() {

        browserSetup();
    }

    @After
    public void teardown() {

        //driver.quit();
    }
}