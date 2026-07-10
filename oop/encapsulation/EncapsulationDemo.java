package oop.encapsulation;

public class EncapsulationDemo {
    public static void main(String[] args) {
        System.out.println("Demonstrating Encapsulation in Test Automation:");

        LoginPage page = new LoginPage();

        // 1. Trying to access private fields directly would fail compilation!
        // Uncommenting the next line will cause a compilation error:
        // page.usernameLocator = "new-id"; // Compile error: usernameLocator has private access in LoginPage

        // 2. Reading state through public getter
        System.out.println("\nPage title initially: " + page.getPageTitle());

        // 3. Modifying state through public setter (controlled access)
        page.setPageTitle(""); // Should trigger warning
        page.setPageTitle("Secure Login Portal V2");
        System.out.println("Page title updated: " + page.getPageTitle());

        // 4. Performing actions without touching the locators directly
        System.out.println("\nExecuting login operation:");
        page.login("john_doe", "password123");
    }
}
