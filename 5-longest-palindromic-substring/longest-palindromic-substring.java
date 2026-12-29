class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        int start = 0;
        int maxLen = 1; // At least 1 char is always a palindrome

        // Generate all substrings s[i..j]
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                // Only check if this substring can beat maxLen
                if (j - i + 1 > maxLen && isPalindrome(s, i, j)) {
                    start = i;
                    maxLen = j - i + 1;
                }
            }
        }

        return s.substring(start, start + maxLen);
    }

    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}