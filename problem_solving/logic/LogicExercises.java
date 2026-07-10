package problem_solving.logic;

import java.util.ArrayList;
import java.util.List;

/**
 * Coding Exercises: Logic & Math
 *
 * Basic algorithm logic is a staple of testing interviews.
 * They check your understanding of conditionals, loops, modulus operations, and recursive thinking.
 *
 * INSTRUCTIONS:
 * Implement the methods below labeled with // TODO.
 * Run this class main method to execute the built-in tests and verify!
 */
public class LogicExercises {

    /**
     * Question 1: FizzBuzz
     * Return a list of string representations of numbers from 1 to n.
     * But:
     * - For multiples of 3, output "Fizz" instead of the number.
     * - For multiples of 5, output "Buzz".
     * - For multiples of both 3 and 5, output "FizzBuzz".
     * Example: n = 15 -> should return:
     * ["1", "2", "Fizz", "4", "Buzz", "Fizz", "7", "8", "Fizz", "Buzz", "11", "Fizz", "13", "14", "FizzBuzz"]
     */
    public static List<String> fizzBuzz(int n) {
        List<String> result = new ArrayList<>();
        // TODO: Implement your solution here
        return result;
    }

    /**
     * Question 2: Fibonacci Number
     * The Fibonacci numbers are a sequence where each number is the sum of the two preceding ones,
     * starting from 0 and 1.
     * F(0) = 0, F(1) = 1
     * F(n) = F(n-1) + F(n-2) for n > 1.
     * Given n, calculate F(n).
     * Example: n = 6 -> return 8 (sequence: 0, 1, 1, 2, 3, 5, 8)
     */
    public static int fibonacci(int n) {
        if (n <= 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        // TODO: Implement your solution here
        return 0;
    }

    // --- TEST RUNNER ---
    // Do not modify the code below. Run this main method to check your implementations!
    public static void main(String[] args) {
        int passed = 0;
        int total = 0;

        System.out.println("=== RUNNING LOGIC EXERCISE TESTS ===");

        // Test 1: FizzBuzz
        total++;
        try {
            List<String> fb = fizzBuzz(15);
            if (fb.size() == 15 && 
                "Fizz".equals(fb.get(2)) && 
                "Buzz".equals(fb.get(4)) && 
                "FizzBuzz".equals(fb.get(14)) &&
                "1".equals(fb.get(0))) {
                System.out.println("✓ Test 1 Passed: fizzBuzz(15) returned correct output!");
                passed++;
            } else {
                System.out.println("✗ Test 1 Failed: Output list was incorrect: " + fb);
            }
        } catch (Exception e) {
            System.out.println("✗ Test 1 Failed with Exception: " + e.getMessage());
        }

        // Test 2: Fibonacci
        total++;
        try {
            int fib6 = fibonacci(6);
            int fib10 = fibonacci(10);
            if (fib6 == 8 && fib10 == 55) {
                System.out.println("✓ Test 2 Passed: fibonacci(6) -> 8, fibonacci(10) -> 55");
                passed++;
            } else {
                System.out.println("✗ Test 2 Failed: Expected F(6)=8 and F(10)=55, but got F(6)=" + fib6 + ", F(10)=" + fib10);
            }
        } catch (Exception e) {
            System.out.println("✗ Test 2 Failed with Exception: " + e.getMessage());
        }

        System.out.println("\nSummary: " + passed + "/" + total + " tests passed.");
        if (passed == total) {
            System.out.println("⭐ Excellent work! All logic tests passed.");
        } else {
            System.out.println("⚠️ Keep going! Check the TODOs and try again. Refer to LogicExercisesSolution.java if you get stuck.");
        }
    }
}
