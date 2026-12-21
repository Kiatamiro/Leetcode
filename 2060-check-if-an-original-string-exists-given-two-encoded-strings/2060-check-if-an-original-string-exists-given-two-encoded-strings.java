class Solution {
    private Set<Long> visited = new HashSet<>();
    private String s1, s2;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        long state = ((long) i << 32) | ((long) j << 16) | (diff + 1000);
        if (!visited.add(state)) {
            return false;
        }

        if (diff <= 0 && i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < s1.length() && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num)) return true;
            }
            return false;
        }

        if (diff >= 0 && j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < s2.length() && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (dfs(i, k + 1, diff - num)) return true;
            }
            return false;
        }

        if (diff > 0 && j < s2.length()) return dfs(i, j + 1, diff - 1);
        if (diff < 0 && i < s1.length()) return dfs(i + 1, j, diff + 1);

        if (i < s1.length() && j < s2.length() && s1.charAt(i) == s2.charAt(j)) {
            return dfs(i + 1, j + 1, 0);
        }

        return false;
    }
}

