package second;

// TreeNode class təyini
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

public class ConvertSortedArrayToBinarySearchTree {

    // Main metod
    public TreeNode sortedArrayToBST(int[] nums) {
        return buildBST(nums, 0, nums.length - 1);
    }

    // Rekursiv köməkçi metod
    private TreeNode buildBST(int[] nums, int left, int right) {
        if (left > right) return null; // boş array

        int mid = left + (right - left) / 2; // ortadakı element
        TreeNode node = new TreeNode(nums[mid]);

        node.left = buildBST(nums, left, mid - 1);  // sol subtree
        node.right = buildBST(nums, mid + 1, right); // sağ subtree

        return node;
    }

    // Test etmək üçün main
    public static void main(String[] args) {
        ConvertSortedArrayToBinarySearchTree converter = new ConvertSortedArrayToBinarySearchTree();
        int[] nums = {-10, -3, 0, 5, 9};
        TreeNode root = converter.sortedArrayToBST(nums);
        printTree(root, "", true);
    }

    // Ağacı konsola çap etmək üçün metod
    public static void printTree(TreeNode node, String prefix, boolean isTail) {
        if (node == null) return;
        System.out.println(prefix + (isTail ? "└── " : "├── ") + node.val);
        printTree(node.left, prefix + (isTail ? "    " : "│   "), false);
        printTree(node.right, prefix + (isTail ? "    " : "│   "), true);
    }
}
