package org.example.kiemthu;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ArrayCalculatorTest {

    private final ArrayCalculator calculator = new ArrayCalculator();

    // Equivalence Partitioning Tests
    @Test
    void testSum_EmptyArray_ShouldReturnZero() {
        // Test case for an empty array (equivalence class)
        int[] arr = {};
        assertEquals(0, calculator.sum(arr), "Sum of an empty array should be 0");
    }

    @Test
    void testSum_SingleElementArray_ShouldReturnElementValue() {
        // Test case for a single-element array (equivalence class)
        int[] arr = {5};
        assertEquals(5, calculator.sum(arr), "Sum of a single element array should be the element itself");
    }

    @Test
    void testSum_NormalArray_ShouldReturnCorrectSum() {
        // Test case for a typical array with multiple elements (equivalence class)
        int[] arr = {1, 2, 3, 4, 5};
        assertEquals(15, calculator.sum(arr), "Sum of a normal array should be calculated correctly");
    }

    @Test
    void testSum_ArrayWithNegativeNumbers_ShouldReturnCorrectSum() {
        // Test case for an array containing negative numbers (equivalence class)
        int[] arr = {-1, -2, 3, 4};
        assertEquals(4, calculator.sum(arr), "Sum should be correct for array with negative numbers");
    }

    @Test
    void testSum_NullArray_ShouldReturnZero() {
        // Test case for a null array (equivalence class)
        assertEquals(0, calculator.sum(null), "Sum of a null array should be 0");
    }

    // Boundary Value Analysis Tests (for values 1-1000)
    @Test
    void testSum_ArrayWithLowerBoundValue() {
        // Test case with the minimum boundary value (1)
        int[] arr = {1, 5, 10};
        assertEquals(16, calculator.sum(arr));
    }

    @Test
    void testSum_ArrayWithUpperBoundValue() {
        // Test case with the maximum boundary value (1000)
        int[] arr = {1000, 50, 100};
        assertEquals(1150, calculator.sum(arr));
    }

    @Test
    void testSum_ArrayWithValuesJustInsideBounds() {
        // Test case with values just above the lower bound and just below the upper bound
        int[] arr = {2, 999};
        assertEquals(1001, calculator.sum(arr));
    }
    
    @Test
    void testSum_ArrayWithValuesOutsideBounds() {
        // Test case with values just outside the specified range (0 and 1001)
        int[] arr = {0, 1001};
        assertEquals(1001, calculator.sum(arr), "Sum should handle values outside the typical range");
    }

    @Test
    void testSum_MixedValuesIncludingBounds() {
        // Test case with a mix of regular values and boundary values
        int[] arr = {1, 500, 1000};
        assertEquals(1501, calculator.sum(arr));
    }
}
