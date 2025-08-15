package first;

import java.util.Arrays;

public class RemoveElement {

    // removeElement metodu
    public static int removeElement(int[] nums, int val) {
        int i = 0; // yavaş göstərici
        for (int j = 0; j < nums.length; j++) {
            if (nums[j] != val) {
                nums[i] = nums[j]; // val olmayan elementi i-mövqeyinə qoy
                i++; // növbəti mövqeyə keç
            }
        }
        return i; // val olmayan elementlərin sayı
    }

    // main metodu nümunə üçün
    public static void main(String[] args) {
        int[] nums = {0, 1, 2, 2, 3, 0, 4, 2};
        int val = 2;

        int k = removeElement(nums, val);

        System.out.println("Number of elements not equal to " + val + ": " + k);
        System.out.print("Array after removing " + val + ": ");
        for (int i = 0; i < k; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
