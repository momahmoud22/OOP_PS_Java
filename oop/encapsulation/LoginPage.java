package oop.encapsulation;

/**
 * LoginPage demonstrates Encapsulation (Data Hiding) in Page Object Model (POM).
 *
 * Why Encapsulation is vital for QA Automation:
 * 1. Element Protection: Locators (usernameField, passwordField) are kept 'private'.
 *    Test classes cannot modify or interact with them directly. This prevents test scripts
 *    from breaking because they tried to interact with raw elements without using the page flow.
 * 2. Ease of Maintenance: If the developer changes the ID of username from 'user' to 'txtUsername',
 *    we only update it in this file. All test scripts that call 'login()' remain unchanged.
 */
public class LoginPage {
    // 1. Declare fields as private to hide them from other classes (like Test classes).
    private String usernameLocator = "id=user";
    private String passwordLocator = "id=pass";
    private String loginBtnLocator = "css=.btn-login";
    private String pageTitle = "Welcome to Secure Portal";

    // 2. Provide public getter/setter methods with controlled access.
    // Notice we do NOT provide setters for locators, because they shouldn't be changed externally!
    public String getPageTitle() {
        return pageTitle;
    }

    // Example of a controlled setter: Validating inputs before setting page settings.
    public void setPageTitle(String pageTitle) {
        if (pageTitle == null || pageTitle.isEmpty()) {
            System.out.println("[Warning] Title cannot be empty. Setting aborted.");
        } else {
            this.pageTitle = pageTitle;
        }
    }

    // 3. Expose public action methods to represent page behaviors.
    // The test class calls these high-level actions, hiding the locator details inside.
    public void login(String username, String password) {
        System.out.println("[LoginPage] Step 1: Entering username '" + username + "' in element " + usernameLocator);
        System.out.println("[LoginPage] Step 2: Entering password '*****' in element " + passwordLocator);
        System.out.println("[LoginPage] Step 3: Clicking login button " + loginBtnLocator);
        System.out.println("[LoginPage] Status: Login action dispatched.");
    }
}
