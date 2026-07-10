package oop.abstraction.interface_demo;

/**
 * FirefoxDriver is a concrete class that implements the Driver interface.
 * It provides Firefox-specific implementation details (using Geckodriver / Marionette).
 */
public class FirefoxDriver implements Driver {

    @Override
    public void get(String url) {
        System.out.println("[Firefox] Navigating to: " + url + " using Gecko engine.");
    }

    @Override
    public void findElement(String locator) {
        System.out.println("[Firefox] Locating element using Marionette protocol with locator: " + locator);
    }

    @Override
    public void click(String locator) {
        System.out.println("[Firefox] Triggering native UI click action on element: " + locator);
    }

    @Override
    public void close() {
        System.out.println("[Firefox] Stopping Marionette session and shutting down firefox process.");
    }
}
