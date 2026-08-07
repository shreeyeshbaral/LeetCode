
import java.util.Scanner;

class Solution {

    public int[] twoSum(int[] numbers, int target) {

        int i = 0;                       // start from 0
        int j = numbers.length - 1;      // last index

        while (i < j) {

            int sum = numbers[i] + numbers[j];

            if (sum == target) {
                return new int[]{i+1, j+1};
            }

            if (sum < target) {
                i++;
            } else {
                j--;
            }
        }

        return new int[]{-1, -1};   // if no pair found
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Size:");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter numbers in sorted order:");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        System.out.println("Enter target:");
        int target = sc.nextInt();

        Solution obj = new Solution();
        int[] result = obj.twoSum(numbers, target);

        System.out.println("Indices: " + result[0] + " " + result[1]);

        sc.close();
    }
}
