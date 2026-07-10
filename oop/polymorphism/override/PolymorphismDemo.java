package oop.polymorphism.override;

import oop.polymorphism.overload.SearchHelper;

public class PolymorphismDemo {
    public static void main(String[] args) {
        System.out.println("=== PART 1: Method Overloading (Compile-time Polymorphism) ===");
        SearchHelper searcher = new SearchHelper();
        
        // Java resolves which method to call at compile-time based on the arguments passed:
        searcher.search("Selenium WebDriver");
        searcher.search("Playwright", 10);
        searcher.search("Appium", 15, true);

        System.out.println("\n=== PART 2: Method Overriding (Runtime Polymorphism) ===");
        
        // Polymorphic reference: Parent type variable holding child object
        // The JVM resolves the method call at runtime based on the actual object type, not the reference type!
        BaseDriver driver1 = new BaseDriver();
        BaseDriver driver2 = new CustomDriver(); // Upcasting

        System.out.println("Scenario A: Calling methods on BaseDriver reference:");
        driver1.findElement("id=username");
        driver1.click("id=username");

        System.out.println("\nScenario B: Calling methods on CustomDriver reference (polymorphically):");
        driver2.findElement("id=username");
        driver2.click("id=username");
        
        System.out.println("\nNotice how the CustomDriver's overridden methods were called at runtime!");
    }
}
