class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set= new HashSet<>();
        int n= s.length();
        int low=0;
        int max=0;

        for(int high = 0; high < n; high++) {

            while(set.contains(s.charAt(high))){
                set.remove(s.charAt(low));
                low++;

            }
            set.add(s.charAt(high));
            max=Math.max(max,high-low+1);

        }
        return max;


    }
}