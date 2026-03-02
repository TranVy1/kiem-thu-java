package org.example.kiemthu;

public class ArrayCalculator {
    public int sum(int[] arr) {
        if (arr == null) {
            return 0;
        }
        int sum = 0;
        for (int i : arr) {
            sum += i;
        }
        return sum;
    }
}
