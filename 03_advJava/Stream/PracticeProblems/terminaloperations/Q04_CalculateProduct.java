package PracticeProblems.terminaloperations;

import java.util.Arrays;

/**
 * Topic: Terminal Operations and Optional
 * Q04. Calculate the product.
 */
public class Q04_CalculateProduct {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6 };
        int product = Arrays.stream(arr).reduce(1, (a, b) -> a * b);
        System.out.println(product);
    }
}
