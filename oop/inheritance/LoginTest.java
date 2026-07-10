package oop.inheritance;

/**
 * LoginTest is a Subclass (Child Class) that inherits from BaseTest.
 * It uses the 'extends' keyword.
 *
 * It automatically inherits 'driverType', 'baseUrl', 'setUp()', and 'tearDown()' from BaseTest.
 */
public class LoginTest extends BaseTest {

    // Constructor of child class must call the constructor of the parent class
    // using the 'super' keyword as the very first statement.
    public LoginTest(String driverType) {
        super(driverType);
        System.out.println("[LoginTest] LoginTest constructor called.");
    }

    // Specific test logic only applicable to login page
    public void testValidLogin() {
        System.out.println("[LoginTest] Executing testValidLogin...");
        System.out.println("[LoginTest] Navigating to: " + baseUrl + "/login");
        System.out.println("[LoginTest] Entering valid username and password.");
        System.out.println("[LoginTest] Asserting that Dashboard page is displayed.");
    }

    public void testInvalidLogin() {
        System.out.println("[LoginTest] Executing testInvalidLogin...");
        System.out.println("[LoginTest] Navigating to: " + baseUrl + "/login");
        System.out.println("[LoginTest] Entering wrong credentials.");
        System.out.println("[LoginTest] Asserting that validation error message is shown.");
    }
}
