package oop.abstraction.abstract_class;

/**
 * BaseComponent is an abstract class representing any UI component on a webpage.
 * Unlike interfaces, abstract classes:
 * 1. Can hold state (variables like locator).
 * 2. Can provide common concrete methods (like highlight, hover) shared by all components.
 * 3. Can have abstract methods (like click, getValue) that child components must implement.
 */
public abstract class BaseComponent {
    protected String locator;
    protected String name;

    // Constructor to initialize state
    public BaseComponent(String name, String locator) {
        this.name = name;
        this.locator = locator;
    }

    // Concrete method: All components share this exact logic
    public void highlight() {
        System.out.println("Highlighting component [" + name + "] with yellow border using locator: " + locator);
    }

    // Concrete method: Another shared utility
    public void hover() {
        System.out.println("Hovering mouse cursor over component [" + name + "]");
    }

    // Abstract method: Every UI component clicks differently (e.g., dynamic delays, scroll-to-view).
    // Child classes must provide their own click logic.
    public abstract void click();

    // Abstract method: Retrieving text/value varies depending on component type.
    public abstract String getValue();
}
