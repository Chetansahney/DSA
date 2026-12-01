class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab  = lcm(a, b);
        long bc  = lcm(b, c);
        long ac  = lcm(a, c);
        long abc = lcm(ab, c);

        long lo = 1, hi = 2_000_000_000L;      // answer is guaranteed ≤ 2e9
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            long cnt = mid / a + mid / b + mid / c
                     - mid / ab - mid / bc - mid / ac
                     + mid / abc;
            if (cnt >= n) hi = mid;            // mid might be the answer, keep it
            else          lo = mid + 1;        // too few, go right
        }
        return (int) lo;
    }

    private long gcd(long x, long y) {
        while (y != 0) { long t = x % y; x = y; y = t; }
        return x;
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;              // divide first to avoid overflow
    }
}