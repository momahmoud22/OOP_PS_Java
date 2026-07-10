package problem_solving.logic;

import java.util.ArrayList;
import java.util.List;

/**
 * Coding Exercises Solutions: Logic & Math
 *
 * This class provides complete solutions along with Time and Space complexity explanations.
 */
public class LogicExercisesSolution {

    /**
     * Question 1: FizzBuzz
     *
     * Time Complexity: O(N) because we iterate from 1 to N.
     * Space Complexity: O(N) or O(1) auxiliary space (excluding the output list which holds the results).
     */
    public static List<String> fizzBuzz(int n) {
        List<String> result = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            boolean isDivisibleBy3 = (i % 3 == 0);
            boolean isDivisibleBy5 = (i % 5 == 0);

            if (isDivisibleBy3 && isDivisibleBy5) {
                result.add("FizzBuzz");
            } else if (isDivisibleBy3) {
                result.add("Fizz");
            } else if (isDivisibleBy5) {
                result.add("Buzz");
            } else {
                result.add(String.valueOf(i));
            }
        }

        return result;
    }

    /**
     * Question 2: Fibonacci Number
     *
     * Time Complexity: O(N) since we loop N times.
     * Space Complexity: O(1) auxiliary space. We only store the previous two numbers in variables.
     *
     * Note on Interview Discussion:
     * - Recursive approach:
     *   public static int fib(int n) {
     *       if (n <= 1) return n;
     *       return fib(n-1) + fib(n-2);
     *   }
     *   This has O(2^N) time complexity (exponential!) and O(N) space complexity due to the recursive call stack.
     *   It is highly inefficient for larger numbers. Always mention that the iterative approach is better.
     */
    public static int fibonacci(int n) {
        if (n <= 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }

        int prev2 = 0; // F(0)
        int prev1 = 1; // F(1)
        int current = 0;

        for (int i = 2; i <= n; i++) {
            current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }

        return current;
    }

    // --- TEST RUNNER ---
    public static void main(String[] args) {
        System.out.println("=== RUNNING LOGIC SOLUTIONS ===");
        System.out.println("fizzBuzz(15) -> " + fizzBuzz(15));
        System.out.println("fibonacci(6) -> " + fibonacci(6));
        System.out.println("fibonacci(10) -> " + fibonacci(10));
    }
}
