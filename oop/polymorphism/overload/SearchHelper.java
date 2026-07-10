package oop.polymorphism.overload;

/**
 * SearchHelper demonstrates Method Overloading (Compile-time Polymorphism).
 *
 * In QA automation, we often want to search/interact with elements in different ways.
 * Instead of creating methods like:
 * - searchByText(String text)
 * - searchByTextAndTimeout(String text, int timeout)
 * - searchByTextAndTimeoutAndHighlight(String text, int timeout, boolean highlight)
 *
 * We use Overloading! They all share the same name: search().
 *
 * Rules of Overloading:
 * 1. Must have the same method name.
 * 2. Must have different parameter lists (different types, number, or order of parameters).
 * 3. Return type can be the same or different (but return type alone cannot distinguish overloaded methods).
 */
public class SearchHelper {

    // Overloaded Method 1: Search with default settings
    public void search(String keyword) {
        System.out.println("[SearchHelper] Searching for: '" + keyword + "' with default timeout (5s) and no highlighting.");
    }

    // Overloaded Method 2: Search with a custom timeout
    public void search(String keyword, int timeoutSeconds) {
        System.out.println("[SearchHelper] Searching for: '" + keyword + "' with custom timeout: " + timeoutSeconds + "s.");
    }

    // Overloaded Method 3: Search with custom timeout and highlighting flag
    public void search(String keyword, int timeoutSeconds, boolean highlight) {
        System.out.println("[SearchHelper] Searching for: '" + keyword + "' | Timeout: " + timeoutSeconds + "s | Highlight: " + highlight);
    }
}
