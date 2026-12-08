class Solution {
    public boolean isPalindrome(int x) {
        int digit;
        int original = x;
        long reverse = 0;

        if (x < 0) {
            return false;
        } else {
            while (x > 0) {
                digit = x % 10;
                reverse = reverse * 10 + digit;
                x = x / 10;
            }
        }
        return original == reverse;
    }
}