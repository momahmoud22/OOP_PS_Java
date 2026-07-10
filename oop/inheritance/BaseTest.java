package oop.inheritance;

/**
 * BaseTest acts as the Superclass (Parent Class).
 * It holds the common fields and setup/teardown routines that every test needs.
 *
 * Benefits of Inheritance for QA:
 * 1. Code Reusability: Write driver initialization, base URL configuration,
 *    and tearDown teardown logic once in BaseTest, reuse it across 100s of test classes.
 * 2. Maintainability: If we switch the default browser or URL, we edit BaseTest in one place.
 */
public class BaseTest {
    // Fields that will be inherited by all subclasses.
    // protected makes them accessible to child classes (subclasses) directly.
    protected String driverType;
    protected String baseUrl;

    public BaseTest(String driverType) {
        this.driverType = driverType;
        this.baseUrl = "https://my-app.com";
        System.out.println("[BaseTest] BaseTest constructor called. Target environment: " + baseUrl);
    }

    public void setUp() {
        System.out.println("[BaseTest] ---> INIT: Initializing " + driverType + " session...");
        System.out.println("[BaseTest] ---> CONFIG: Setting implicit wait (10s) and maximizing window...");
    }

    public void tearDown() {
        System.out.println("[BaseTest] ---> CLEANUP: Closing browser driver and releasing resources.");
    }
}
