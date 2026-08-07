class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] ans = new int[2 * n];

        int index = 0;

        for (int i = 0; i < n; i++) {
            ans[index++] = nums[i];     // x part
            ans[index++] = nums[i + n]; // y part
        }

        return ans;
    }
    public static void main(String[] args) {
        Solution obj=new Solution();
        int[] nums = {2, 5, 1, 3, 4, 7};
        int n = 3;

        int[] ans = obj.shuffle(nums, n);

        System.out.print("Output: [");
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i]);
            if (i < ans.length - 1) System.out.print(",");
        }
        System.out.println("]");
    }
           
}
