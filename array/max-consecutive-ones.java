class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count=0;
        int max=0;
        for(int num: nums){
            if(num==1){
                count++;
                if(count>max){
                    max=count;

                }

            }else{
                count=0;
            }
        }return max;
    }
    public static void main(String[]args){
        Solution obj=new Solution();
        int[] nums={1,1,0,1,1,1};
        System.out.println("output: "+obj.findMaxConsecutiveOnes(nums));

    }
}