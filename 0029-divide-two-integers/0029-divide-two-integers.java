class Solution {
    public int divide(int dividend, int divisor) {

        // Overflow case
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        // Convert to long to avoid overflow
        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);

        int sign = 1;

        // Check sign
        if ((dividend < 0 && divisor > 0) ||
            (dividend > 0 && divisor < 0)) {
            sign = -1;
        }

        long result = 0;

        while (a >= b) {
            long temp = b;
            long multiple = 1;

            // Double divisor using bit shifting
            while (a >= (temp << 1)) {
                temp = temp << 1;
                multiple = multiple << 1;
            }

            a = a - temp;
            result = result + multiple;
        }

        // Apply negative sign without multiplication
        if (sign == -1) {
            result = -result;
        }

        return (int) result;
    }
}