package second;

import java.util.Arrays;

public class PlusOne {

    public static int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i]++;
            if (digits[i] < 10) {
                return digits; // carry yoxdur, nəticəni qaytar
            }
            digits[i] = 0; // carry var, növbəti rəqəmə keç
        }
        // Əgər bütün rəqəmlər 9-dursa, yeni array yaradılır
        int[] newNumber = new int[digits.length + 1];
        newNumber[0] = 1;
        return newNumber;
    }

    // Test üçün main metodu
    public static void main(String[] args) {
        int[] digits1 = {1, 2, 3};
        int[] digits2 = {4, 3, 2, 1};
        int[] digits3 = {9};

        System.out.println(Arrays.toString(plusOne(digits1))); // [1, 2, 4]
        System.out.println(Arrays.toString(plusOne(digits2))); // [4, 3, 2, 2]
        System.out.println(Arrays.toString(plusOne(digits3))); // [1, 0]
    }
}
