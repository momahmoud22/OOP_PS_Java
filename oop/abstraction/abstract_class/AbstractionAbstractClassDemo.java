package oop.abstraction.abstract_class;

public class AbstractionAbstractClassDemo {
    public static void main(String[] args) {
        System.out.println("Demonstrating Abstract Class Abstraction in Test Automation:");

        // Create an instance of a concrete subclass (Button) using polymorphic reference
        BaseComponent submitBtn = new Button("Submit Button", "//button[@id='submit']");

        // 1. Call inherited concrete methods
        submitBtn.highlight();
        submitBtn.hover();

        // 2. Call implemented abstract methods
        submitBtn.click();
        String val = submitBtn.getValue();
        System.out.println("Returned value: " + val);
    }
}
