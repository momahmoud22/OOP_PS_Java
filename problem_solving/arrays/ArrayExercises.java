package problem_solving.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Coding Exercises: Arrays & Collections
 *
 * Arrays and Collections (Lists, Sets, Maps) are fundamental in QA automation.
 * E.g., driver.findElements() returns a List<WebElement>. You must search, filter,
 * or verify elements inside that list.
 *
 * INSTRUCTIONS:
 * Implement the methods below labeled with // TODO.
 * Run this class main method to execute the built-in tests and verify!
 */
public class ArrayExercises {

    /**
     * Question 1: Find Duplicates in an Array
     * Given an integer array, find all elements that appear more than once.
     * Example: [4, 3, 2, 7, 8, 2, 3, 1] -> [2, 3] (order doesn't matter)
     * Hint: You can use nested loops (O(N^2)), sorting (O(N log N)), or a HashSet (O(N)).
     */
    public static List<Integer> findDuplicates(int[] arr) {
        List<Integer> duplicates = new ArrayList<>();
        if (arr == null || arr.length == 0) {
            return duplicates;
        }
        // TODO: Implement your solution here
        return duplicates;
    }

    /**
     * Question 2: Find Maximum and Minimum in an Array
     * Return an array of size 2, where index 0 is the Minimum value, and index 1 is the Maximum value.
     * Example: [5, 12, 9, 3, 21, 15] -> [3, 21]
     */
    public static int[] findMaxMin(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[]{};
        }
        // TODO: Implement your solution here
        return new int[]{0, 0};
    }

    /**
     * Question 3: Two Sum
     * Given an array of integers nums and an integer target, return indices of the two numbers
     * such that they add up to target.
     * Example: nums = [2, 7, 11, 15], target = 9 -> return [0, 1] (since nums[0] + nums[1] == 9)
     * Hint: You can do this in O(N^2) using nested loops, or O(N) using a HashMap.
     */
    public static int[] twoSum(int[] nums, int target) {
        if (nums == null || nums.length < 2) {
            return new int[]{};
        }
        // TODO: Implement your solution here
        return new int[]{};
    }

    // --- TEST RUNNER ---
    // Do not modify the code below. Run this main method to check your implementations!
    public static void main(String[] args) {
        int passed = 0;
        int total = 0;

        System.out.println("=== RUNNING ARRAY EXERCISE TESTS ===");

        // Test 1: Find Duplicates
        total++;
        try {
            int[] testArr = {4, 3, 2, 7, 8, 2, 3, 1};
            List<Integer> dups = findDuplicates(testArr);
            // Convert to list comparison
            if (dups.contains(2) && dups.contains(3) && dups.size() == 2) {
                System.out.println("✓ Test 1 Passed: findDuplicates([4, 3, 2, 7, 8, 2, 3, 1]) -> " + dups);
                passed++;
            } else {
                System.out.println("✗ Test 1 Failed: Expected duplicate values to contain exactly [2, 3], but got: " + dups);
            }
        } catch (Exception e) {
            System.out.println("✗ Test 1 Failed with Exception: " + e.getMessage());
        }

        // Test 2: Find Max and Min
        total++;
        try {
            int[] testArr = {5, 12, 9, 3, 21, 15};
            int[] minMax = findMaxMin(testArr);
            if (minMax.length == 2 && minMax[0] == 3 && minMax[1] == 21) {
                System.out.println("✓ Test 2 Passed: findMaxMin([5, 12, 9, 3, 21, 15]) -> " + Arrays.toString(minMax));
                passed++;
            } else {
                System.out.println("✗ Test 2 Failed: Expected [3, 21], but got: " + Arrays.toString(minMax));
            }
        } catch (Exception e) {
            System.out.println("✗ Test 2 Failed with Exception: " + e.getMessage());
        }

        // Test 3: Two Sum
        total++;
        try {
            int[] nums = {2, 7, 11, 15};
            int target = 9;
            int[] result = twoSum(nums, target);
            if (result.length == 2 && ((result[0] == 0 && result[1] == 1) || (result[0] == 1 && result[1] == 0))) {
                System.out.println("✓ Test 3 Passed: twoSum([2, 7, 11, 15], 9) -> " + Arrays.toString(result));
                passed++;
            } else {
                System.out.println("✗ Test 3 Failed: Expected indices [0, 1], but got: " + Arrays.toString(result));
            }
        } catch (Exception e) {
            System.out.println("✗ Test 3 Failed with Exception: " + e.getMessage());
        }

        System.out.println("\nSummary: " + passed + "/" + total + " tests passed.");
        if (passed == total) {
            System.out.println("⭐ Excellent work! All array tests passed.");
        } else {
            System.out.println("⚠️ Keep going! Check the TODOs and try again. Refer to ArrayExercisesSolution.java if you get stuck.");
        }
    }
}
