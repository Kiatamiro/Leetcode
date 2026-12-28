class Solution {
    public String strWithout3a3b(int a, int b) {
        StringBuilder sb = new StringBuilder();
        while (a > 0 && b > 0) {
            if (a > b) {
                sb.append("aab");
                a -= 2;
                b -= 1;
            } else if (b > a) {
                sb.append("bba");
                b -= 2;
                a -= 1;
            } else {
                sb.append("ab");
                a -= 1;
                b -= 1;
            }
        }
        if (a > 0) {
            sb.append("a".repeat(a));
        }
        if (b > 0) {
            sb.append("b".repeat(b));
        }
        return sb.toString();
    }
}
