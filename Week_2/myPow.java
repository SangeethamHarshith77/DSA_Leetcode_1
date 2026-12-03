class Solution {
    public double myPow(double x, int n) {
        long exponent = n;

        if (exponent < 0) {
            exponent = -exponent;
        }

        double result = 1.0;

        while (exponent > 0) {
            if ((exponent & 1) == 1) {
                result *= x;
            }

            x *= x;
            exponent >>= 1;
        }

        if (n < 0) {
            return 1.0 / result;
        }

        return result;
    }
}