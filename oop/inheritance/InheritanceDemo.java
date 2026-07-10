package oop.inheritance;

public class InheritanceDemo {
    public static void main(String[] args) {
        System.out.println("Demonstrating Inheritance in Test Automation:\n");

        // Instantiating the LoginTest class
        LoginTest test = new LoginTest("ChromeDriver");

        // 1. Calling setUp() which is defined in BaseTest (inherited)
        test.setUp();

        // 2. Calling test methods defined in LoginTest
        System.out.println();
        test.testValidLogin();
        System.out.println();
        test.testInvalidLogin();
        System.out.println();

        // 3. Calling tearDown() which is defined in BaseTest (inherited)
        test.tearDown();
    }
}
