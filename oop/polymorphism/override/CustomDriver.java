package oop.polymorphism.override;

/**
 * CustomDriver extends BaseDriver and overrides its methods.
 * This is Runtime Polymorphism (Method Overriding).
 *
 * In QA automation frameworks, overriding is used to wrap raw actions (like clicking or finding elements)
 * with robust behaviors:
 * 1. Waiting for elements to be visible before interacting.
 * 2. Highlighting elements.
 * 3. Adding custom logging or screenshot captures.
 */
public class CustomDriver extends BaseDriver {

    // Overriding findElement to include explicit wait logging
    @Override
    public void findElement(String locator) {
        System.out.println("[CustomDriver] [WAIT] Waiting for element to be visible: " + locator);
        super.findElement(locator); // Calling parent's method using super
    }

    // Overriding click to highlight and add extra safety
    @Override
    public void click(String locator) {
        System.out.println("[CustomDriver] [WAIT] Waiting for element to be clickable: " + locator);
        System.out.println("[CustomDriver] [HIGHLIGHT] Flashing element: " + locator);
        super.click(locator); // Call parent method to perform the actual click
    }
}
