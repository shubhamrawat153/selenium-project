package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.testng.asserts.SoftAssert;
import utils.DriverFactory;

public class Hooks {
    private static ThreadLocal<SoftAssert> softAssert = new ThreadLocal<>();

    @Before
    public void launchBrowser() {
        DriverFactory.getDriver(); // Initializes driver
        softAssert.set(new SoftAssert());
    }

    @After
    public void quitBrowser() {
        try {
            softAssert.get().assertAll();   // Report all soft assertions
        } finally {
            softAssert.remove();            // Clean up after scenario
            DriverFactory.quitDriver();     // Quit driver
        }
    }
    public static SoftAssert getSoftAssert() {
        return softAssert.get();
    }
}
