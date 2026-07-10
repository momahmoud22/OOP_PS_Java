package oop.abstraction.interface_demo;

/**
 * Driver represents the abstraction of a Web Browser driver.
 * In QA Automation (like Selenium WebDriver), WebDriver is an interface.
 * It defines WHAT actions a browser can perform, but not HOW it performs them.
 *
 * Benefits of Abstraction for QA:
 * 1. Loosely coupled tests: Test scripts write actions against the Driver interface.
 * 2. Multi-browser support: The same test script can run on Chrome, Firefox, Safari, etc.,
 *    by swapping the underlying implementation class without modifying the test logic.
 */
public interface Driver {
    // These are abstract methods. They do not have a body.
    // Any class implementing this interface MUST provide the implementation details.
    
    void get(String url);
    void findElement(String locator);
    void click(String locator);
    void close();
}
