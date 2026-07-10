package problem_solving.arrays;

import java.util.*;

/**
 * Coding Exercises Solutions: Arrays & Collections
 *
 * This class provides complete solutions along with Time and Space complexity explanations.
 */
public class ArrayExercisesSolution {

    /**
     * Question 1: Find Duplicates in an Array
     *
     * Time Complexity: O(N) where N is the number of elements in the array. We iterate once.
     * Space Complexity: O(N) auxiliary space to store elements in a HashSet.
     */
    public static List<Integer> findDuplicates(int[] arr) {
        List<Integer> duplicates = new ArrayList<>();
        if (arr == null || arr.length == 0) {
            return duplicates;
        }

        // We use a HashSet to keep track of numbers we have already seen.
        // HashSets have O(1) average lookup and insertion time.
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicateSet = new HashSet<>(); // To avoid adding the same duplicate multiple times if it appears 3+ times.

        for (int num : arr) {
            // set.add(num) returns false if the element already exists in the set!
            if (!seen.add(num)) {
                duplicateSet.add(num);
            }
        }

        duplicates.addAll(duplicateSet);
        return duplicates;
    }

    /**
     * Question 2: Find Maximum and Minimum in an Array
     *
     * Time Complexity: O(N) since we perform a single linear scan of the array.
     * Space Complexity: O(1) auxiliary space (we only use two variables to track min and max).
     */
    public static int[] findMaxMin(int[] arr) {
        if (arr == null || arr.length == 0) {
            return new int[]{};
        }

        // Initialize min and max with the first element of the array
        int min = arr[0];
        int max = arr[0];

        // Scan the rest of the array starting from index 1
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i]; // New minimum found
            } else if (arr[i] > max) {
                max = arr[i]; // New maximum found
            }
        }

        return new int[]{min, max};
    }

    /**
     * Question 3: Two Sum
     *
     * Time Complexity: O(N) because we iterate through the array of N elements exactly once.
     * Space Complexity: O(N) due to the HashMap storing up to N elements.
     *
     * Explanation of HashMap Optimization:
     * As we iterate, we look back to see if the complement (target - currentNumber) exists in our map.
     * If it does, we found the pair and return their indices.
     * If not, we store the currentNumber and its index in the map.
     */
    public static int[] twoSum(int[] nums, int target) {
        if (nums == null || nums.length < 2) {
            return new int[]{};
        }

        // Key: the number, Value: its index in the array
        Map<Integer, Integer> numMap = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            
            // Check if complement is in the map
            if (numMap.containsKey(complement)) {
                return new int[]{numMap.get(complement), i};
            }
            
            // Otherwise, store current number and index
            numMap.put(nums[i], i);
        }

        // If no solution is found
        return new int[]{};
    }

    // --- TEST RUNNER ---
    public static void main(String[] args) {
        System.out.println("=== RUNNING ARRAY SOLUTIONS ===");
        int[] testArr = {4, 3, 2, 7, 8, 2, 3, 1};
        System.out.println("findDuplicates([4, 3, 2, 7, 8, 2, 3, 1]) -> " + findDuplicates(testArr));
        
        int[] testArr2 = {5, 12, 9, 3, 21, 15};
        System.out.println("findMaxMin([5, 12, 9, 3, 21, 15]) -> " + Arrays.toString(findMaxMin(testArr2)));
        
        int[] nums = {2, 7, 11, 15};
        System.out.println("twoSum([2, 7, 11, 15], 9) -> " + Arrays.toString(twoSum(nums, 9)));
    }
}
