package problem_solving.strings;

/**
 * Coding Exercises: String Manipulation
 *
 * In QA interviews, String questions are extremely common because testers deal with:
 * - Parsing test reports and log files.
 * - Comparing expected vs actual UI text values.
 * - Processing user inputs and file contents.
 *
 * INSTRUCTIONS:
 * Implement the methods below labeled with // TODO.
 * Once you implement a method, run this class main method to execute the built-in tests and verify!
 */
public class StringExercises {

    /**
     * Question 1: Reverse a String
     * Example: "hello" -> "olleh"
     * Try to do it using multiple methods:
     * - Using StringBuilder/StringBuffer (built-in Java utilities)
     * - Using a loop and character array (manual way)
     */
    public static String reverseString(String str) {
        if (str == null) {
            return null;
        }
        // TODO: Implement your solution here
        return ""; 
    }

    /**
     * Question 2: Reverse the words in a sentence
     * Example: "Java is fun" -> "fun is Java"
     * Hint: Split the string by spaces, and reverse the resulting array of words.
     */
    public static String reverseWords(String sentence) {
        if (sentence == null) {
            return null;
        }
        // TODO: Implement your solution here
        return "";
    }

    /**
     * Question 3: Palindrome Check
     * A palindrome is a word that reads the same backward as forward (case-insensitive).
     * Example: "radar" -> true, "Java" -> false, "Noon" -> true
     */
    public static boolean isPalindrome(String str) {
        if (str == null) {
            return false;
        }
        // TODO: Implement your solution here
        return false;
    }

    /**
     * Question 4: Anagram Check
     * Two words are anagrams if they contain the same characters in a different order.
     * Example: "listen" and "silent" -> true, "hello" and "bello" -> false
     * Hint: Convert strings to char arrays, sort them, and compare if they are equal.
     */
    public static boolean isAnagram(String str1, String str2) {
        if (str1 == null || str2 == null) {
            return false;
        }
        // TODO: Implement your solution here
        return false;
    }

    // --- TEST RUNNER ---
    // Do not modify the code below. Run this main method to check your implementations!
    public static void main(String[] args) {
        int passed = 0;
        int total = 0;

        System.out.println("=== RUNNING STRING EXERCISE TESTS ===");

        // Test 1: Reverse String
        total++;
        try {
            String rev = reverseString("selenium");
            if ("muineles".equals(rev)) {
                System.out.println("✓ Test 1 Passed: reverseString(\"selenium\") -> \"muineles\"");
                passed++;
            } else {
                System.out.println("✗ Test 1 Failed: Expected \"muineles\", but got \"" + rev + "\"");
            }
        } catch (Exception e) {
            System.out.println("✗ Test 1 Failed with Exception: " + e.getMessage());
        }

        // Test 2: Reverse Words
        total++;
        try {
            String revWords = reverseWords("Quality Assurance Testing");
            if ("Testing Assurance Quality".equals(revWords)) {
                System.out.println("✓ Test 2 Passed: reverseWords(\"Quality Assurance Testing\") -> \"Testing Assurance Quality\"");
                passed++;
            } else {
                System.out.println("✗ Test 2 Failed: Expected \"Testing Assurance Quality\", but got \"" + revWords + "\"");
            }
        } catch (Exception e) {
            System.out.println("✗ Test 2 Failed with Exception: " + e.getMessage());
        }

        // Test 3: Palindrome
        total++;
        try {
            boolean pal1 = isPalindrome("Madam");
            boolean pal2 = isPalindrome("tester");
            if (pal1 && !pal2) {
                System.out.println("✓ Test 3 Passed: isPalindrome(\"Madam\") -> true, isPalindrome(\"tester\") -> false");
                passed++;
            } else {
                System.out.println("✗ Test 3 Failed: Madam check=" + pal1 + " (expected true), tester check=" + pal2 + " (expected false)");
            }
        } catch (Exception e) {
            System.out.println("✗ Test 3 Failed with Exception: " + e.getMessage());
        }

        // Test 4: Anagram
        total++;
        try {
            boolean ana1 = isAnagram("debit card", "bad credit");
            boolean ana2 = isAnagram("apple", "apolo");
            if (ana1 && !ana2) {
                System.out.println("✓ Test 4 Passed: isAnagram(\"debit card\", \"bad credit\") -> true, isAnagram(\"apple\", \"apolo\") -> false");
                passed++;
            } else {
                System.out.println("✗ Test 4 Failed: Anagram1=" + ana1 + " (expected true), Anagram2=" + ana2 + " (expected false)");
            }
        } catch (Exception e) {
            System.out.println("✗ Test 4 Failed with Exception: " + e.getMessage());
        }

        System.out.println("\nSummary: " + passed + "/" + total + " tests passed.");
        if (passed == total) {
            System.out.println("⭐ Excellent work! All string tests passed.");
        } else {
            System.out.println("⚠️ Keep going! Check the TODOs and try again. Refer to StringExercisesSolution.java if you get stuck.");
        }
    }
}
