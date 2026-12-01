class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = 2_000_000_000L;

        long lcmAB = lcm(a, b);
        long lcmBC = lcm(b, c);
        long lcmAC = lcm(a, c);
        long lcmABC = lcm(lcmAB, c);

        while (low < high) {
            long mid = low + (high - low) / 2;
            long count = (mid / a) + (mid / b) + (mid / c)
                       - (mid / lcmAB) - (mid / lcmBC) - (mid / lcmAC)
                       + (mid / lcmABC);

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    long gcd(long x, long y) {
        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }

    long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }
}