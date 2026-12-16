class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }
        
        String checker = String.valueOf(x);
        for (int i = 0; i < checker.length() / 2; i++) {
            if (checker.charAt(i) != checker.charAt(checker.length() - 1 - i)) {
                return false;
            }
        }
        return true;
    }
}
