package second;

public class MergeSortedArray {

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1;          // nums1-in sonuncu əsl elementi
        int p2 = n - 1;          // nums2-in sonuncu elementi
        int p = m + n - 1;       // nums1-də yerləşdirəcəyimiz mövqe

        // nums1 və nums2 elementlərini müqayisə edərək sondan yerləşdir
        while (p1 >= 0 && p2 >= 0) {
            if (nums1[p1] > nums2[p2]) {
                nums1[p] = nums1[p1];
                p1--;
            } else {
                nums1[p] = nums2[p2];
                p2--;
            }
            p--;
        }

        // Əgər nums2-də elementlər qalıbsa, onları nums1-ə əlavə et
        while (p2 >= 0) {
            nums1[p] = nums2[p2];
            p2--;
            p--;
        }
    }

    // Test üçün main metodu
    public static void main(String[] args) {
        MergeSortedArray msa = new MergeSortedArray();

        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int m = 3;
        int[] nums2 = {2, 5, 6};
        int n = 3;

        msa.merge(nums1, m, nums2, n);

        // Nəticəni çap et
        for (int num : nums1) {
            System.out.print(num + " ");
        }
    }
}
