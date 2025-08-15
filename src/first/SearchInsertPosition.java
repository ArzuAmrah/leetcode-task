package first;

public class SearchInsertPosition {
    public int searchInsert(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return left; // target arraydə yoxdur, yerləşəcəyi indeks
    }

    // Test üçün main metodu
    public static void main(String[] args) {
        SearchInsertPosition obj = new SearchInsertPosition();

        int[] nums1 = {1, 3, 5, 6};
        System.out.println(obj.searchInsert(nums1, 5)); // Output: 2

        int[] nums2 = {1, 3, 5, 6};
        System.out.println(obj.searchInsert(nums2, 2)); // Output: 1

        int[] nums3 = {1, 3, 5, 6};
        System.out.println(obj.searchInsert(nums3, 7)); // Output: 4
    }
}
