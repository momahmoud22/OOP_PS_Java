package problem_solving.strings;

import java.util.Arrays;

/**
 * Coding Exercises Solutions: String Manipulation
 *
 * This class provides complete solutions along with Time and Space complexity explanations.
 */
public class StringExercisesSolution {

    /**
     * Question 1: Reverse a String
     *
     * Time Complexity: O(N) where N is the length of the string, since we visit every character.
     * Space Complexity: O(N) to store the reversed characters in a new string.
     */
    public static String reverseString(String str) {
        if (str == null) {
            return null;
        }
        
        // Approach A: Using StringBuilder (The idiomatic Java way)
        // return new StringBuilder(str).reverse().toString();

        // Approach B: Manual conversion using char array (Very common in interviews to show you know algorithms)
        char[] chars = str.toCharArray();
        int left = 0;
        int right = chars.length - 1;
        
        while (left < right) {
            // Swap characters
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            
            // Move pointers towards the middle
            left++;
            right--;
        }
        
        return new String(chars);
    }

    /**
     * Question 2: Reverse the words in a sentence
     *
     * Time Complexity: O(N) where N is the length of the sentence, since we split and join words.
     * Space Complexity: O(N) to store the split words array.
     */
    public static String reverseWords(String sentence) {
        if (sentence == null || sentence.trim().isEmpty()) {
            return sentence;
        }

        // Split by one or more spaces (regex: \\s+)
        String[] words = sentence.trim().split("\\s+");
        StringBuilder result = new StringBuilder();

        // Iterate backwards from the last word
        for (int i = words.length - 1; i >= 0; i--) {
            result.append(words[i]);
            if (i > 0) {
                result.append(" "); // Append space between words
            }
        }

        return result.toString();
    }

    /**
     * Question 3: Palindrome Check
     *
     * Time Complexity: O(N) where N is the length of the string.
     * Space Complexity: O(1) auxiliary space (if we do not copy/reverse the string and just use two pointers).
     */
    public static boolean isPalindrome(String str) {
        if (str == null) {
            return false;
        }

        // Clean input: convert to lowercase and remove non-alphanumeric chars if required.
        // For a basic check, we just convert to lowercase.
        String cleanStr = str.toLowerCase();
        
        int left = 0;
        int right = cleanStr.length() - 1;

        while (left < right) {
            if (cleanStr.charAt(left) != cleanStr.charAt(right)) {
                return false; // Not a palindrome
            }
            left++;
            right--;
        }
        
        return true;
    }

    /**
     * Question 4: Anagram Check
     *
     * Time Complexity: O(N log N) where N is the length of the strings, due to the sorting step.
     * Space Complexity: O(N) to store the character arrays.
     *
     * Alternative Approach: Using a frequency map (int[256]) which takes O(N) time and O(1) space.
     */
    public static boolean isAnagram(String str1, String str2) {
        if (str1 == null || str2 == null) {
            return false;
        }

        // Remove spaces and convert to lowercase for comparison
        String s1 = str1.replaceAll("\\s+", "").toLowerCase();
        String s2 = str2.replaceAll("\\s+", "").toLowerCase();

        if (s1.length() != s2.length()) {
            return false; // Cannot be anagrams if lengths differ
        }

        // Convert to char arrays
        char[] array1 = s1.toCharArray();
        char[] array2 = s2.toCharArray();

        // Sort arrays
        Arrays.sort(array1);
        Arrays.sort(array2);

        // Compare sorted arrays
        return Arrays.equals(array1, array2);
    }

    // --- TEST RUNNER ---
    public static void main(String[] args) {
        System.out.println("=== RUNNING SOLUTIONS ===");
        System.out.println("reverseString(\"selenium\") -> " + reverseString("selenium"));
        System.out.println("reverseWords(\"Quality Assurance Testing\") -> " + reverseWords("Quality Assurance Testing"));
        System.out.println("isPalindrome(\"Madam\") -> " + isPalindrome("Madam"));
        System.out.println("isAnagram(\"debit card\", \"bad credit\") -> " + isAnagram("debit card", "bad credit"));
    }
}
