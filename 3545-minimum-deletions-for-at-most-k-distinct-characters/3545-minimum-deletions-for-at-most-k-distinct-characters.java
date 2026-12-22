class Solution {
    public int minDeletion(String s, int k) {
        int[] alfav = new int[26];
        for (char c : s.toCharArray()) {
            alfav[c - 'a']++;
        }
        
        Arrays.sort(alfav);
        
        int res = 0;
        for (int i = 0; i < 26 - k; i++) {
            res += alfav[i];
        }
        return res;
    }
}
