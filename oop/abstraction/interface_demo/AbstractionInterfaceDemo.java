package oop.abstraction.interface_demo;

public class AbstractionInterfaceDemo {
    
    // This method is written against the "Driver" abstraction.
    // It doesn't know (or care) whether it's running Chrome, Firefox, or Safari!
    public static void runTest(Driver driver) {
        System.out.println("\n--- Starting Test Execution ---");
        driver.get("https://example.com/login");
        driver.findElement("id=username");
        driver.findElement("id=password");
        driver.click("id=submit-btn");
        driver.close();
        System.out.println("--- Test Execution Finished Successfully ---\n");
    }

    public static void main(String[] args) {
        System.out.println("Demonstrating Interface Abstraction in Test Automation:");

        // 1. Run the test using Chrome
        System.out.println("Scenario A: Running tests on Chrome Browser");
        Driver chrome = new ChromeDriver();
        runTest(chrome);

        // 2. Run the exact same test on Firefox
        System.out.println("Scenario B: Running tests on Firefox Browser");
        Driver firefox = new FirefoxDriver();
        runTest(firefox);
        
        System.out.println("Notice how runTest(Driver driver) accepts any implementation of Driver!");
    }
}
