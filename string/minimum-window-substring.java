class Solution {
    public String minWindow(String s, String t) {
        // Coaching Note: Your logic is almost perfect! You've implemented the Sliding Window technique correctly.
        // However, there are a few typos causing compilation errors:
        // 1. 'riight' instead of 'right' in the while loop.
        // 2. 'minlength' (lowercase 'l') instead of 'minLength' inside the while loop.
        // 3. 'minlength' (lowercase 'l') in the final if check.
        
        // Time Complexity: O(S + T) where S and T are lengths of strings s and t.
        // Space Complexity: O(1) because the character arrays are fixed size (128).
        // This is the optimal complexity for this problem. Once you fix the typos, you can submit!

        if (s.length() < t.length()) {
            return "";
        }
        int[] required = new int[128];
        int[] window = new int[128];
        for (int i = 0; i < t.length(); i++) {
            required[t.charAt(i)]++;
        }
        int left = 0;
        int right = 0;
        int formed = 0;
        int requiredCharacters = t.length();
        int minLength = Integer.MAX_VALUE;
        int startIndex = 0;
        while (right < s.length()) { // Fixed typo: riight -> right
            char current = s.charAt(right);
            window[current]++;
            if (required[current] > 0 && window[current] <= required[current]) {
                formed++;
            }
            while (formed == requiredCharacters) {
                if (right - left + 1 < minLength) {
                    minLength = right - left + 1; // Fixed typo: minlength -> minLength
                    startIndex = left;
                }
                char leftChar = s.charAt(left);
                window[leftChar]--;

                if (required[leftChar] > 0 && window[leftChar] < required[leftChar]) {
                    formed--;
                }
                left++;
            }
            right++;
        }
        if (minLength == Integer.MAX_VALUE) { // Fixed typo: minlength -> minLength
            return "";
        }
        return s.substring(startIndex, startIndex + minLength);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna