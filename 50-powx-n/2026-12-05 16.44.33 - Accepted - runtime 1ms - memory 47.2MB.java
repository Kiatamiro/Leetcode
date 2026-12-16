class Solution {
    public double myPow(double x, int n) {
        long N = n;
        double res = fastPow(x, Math.abs(N));
        return N < 0 ? 1.0 / res : res;
    }

    private double fastPow(double x, long n) {
        if (n == 0) return 1.0;
        double half = fastPow(x, n / 2);
        if (n % 2 == 0) {
            return half * half;
        }
        return half * half * x;
    }
}
