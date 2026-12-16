class Solution {
    public String longestCommonPrefix(String[] strs) {
        String fast = strs[0];
        
        for (int i = 1; i < strs.length; i++) {
            StringBuilder res = new StringBuilder();
            int minLen = Math.min(fast.length(), strs[i].length());
            
            for (int j = 0; j < minLen; j++) {
                if (fast.charAt(j) == strs[i].charAt(j)) {
                    res.append(strs[i].charAt(j));
                } else {
                    break;
                }
            }
            
            if (res.length() == 0) return "";
            fast = res.toString();
        }
        
        return fast;
    }
}
