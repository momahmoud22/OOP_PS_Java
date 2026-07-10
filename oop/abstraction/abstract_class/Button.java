package oop.abstraction.abstract_class;

/**
 * Button is a concrete subclass of BaseComponent.
 * It inherits state (name, locator) and common behavior (highlight, hover).
 * It MUST implement the abstract methods (click, getValue).
 */
public class Button extends BaseComponent {

    public Button(String name, String locator) {
        super(name, locator); // Pass parameters to the parent constructor
    }

    @Override
    public void click() {
        System.out.println("Scrolling to button [" + name + "] if needed.");
        System.out.println("Clicking Button [" + name + "] via DOM click event.");
    }

    @Override
    public String getValue() {
        System.out.println("Fetching 'value' or 'innerText' attribute of Button [" + name + "].");
        return "Submit Query";
    }
}
