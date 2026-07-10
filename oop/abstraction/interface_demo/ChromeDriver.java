package oop.abstraction.interface_demo;

/**
 * ChromeDriver is a concrete class that implements the Driver interface.
 * It provides Chrome-specific implementation details for the abstract actions.
 */
public class ChromeDriver implements Driver {

    @Override
    public void get(String url) {
        System.out.println("[Chrome] Navigating to: " + url + " using DevTools Protocol.");
    }

    @Override
    public void findElement(String locator) {
        System.out.println("[Chrome] Locating element using blink engine with locator: " + locator);
    }

    @Override
    public void click(String locator) {
        System.out.println("[Chrome] Dispatching mouse click event on element: " + locator);
    }

    @Override
    public void close() {
        System.out.println("[Chrome] Closing chrome window and terminating chromedriver.exe process.");
    }
}
