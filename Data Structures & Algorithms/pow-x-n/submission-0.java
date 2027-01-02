class Solution {
    public double myPow(double x, int n) {
        int exponent = n;
        if (exponent < 0) {
            x = 1 / x;
            exponent = -exponent;
        }
        return findPow(x, exponent);
    }

    private double findPow(double x, int n) {
        if (n == 0) {
            return 1.0;
        }
        double half = findPow(x, n / 2);
        if (n % 2 == 0) {
            return half * half;
        } else {
            return half * half * x;
        }
    }
}
