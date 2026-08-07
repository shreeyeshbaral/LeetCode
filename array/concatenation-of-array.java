public class Solution {
    public static int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] ans = new int[2 * n];

        for (int i = 0; i < n; i++) {
            ans[i] = nums[i];       // first copy
            ans[i + n] = nums[i];   // second copy
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 1};

        int[] ans = getConcatenation(nums);

        // Print output
        System.out.print("Output: [");
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i]);
            if (i < ans.length - 1) System.out.print(",");
        }
        System.out.println("]");
    }
}
