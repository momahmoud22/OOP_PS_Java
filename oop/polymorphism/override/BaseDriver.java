package oop.polymorphism.override;

/**
 * BaseDriver represents a basic driver.
 */
public class BaseDriver {
    
    public void findElement(String locator) {
        System.out.println("[BaseDriver] Finding element by locator: " + locator);
    }

    public void click(String locator) {
        System.out.println("[BaseDriver] Performing raw click on: " + locator);
    }
}
