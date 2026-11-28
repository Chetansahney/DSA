class Solution {
    public int maxLength(int[] nums) {
        int[] primes = {2, 3, 5, 7};
        int[] last = new int[8];               // last index where prime p was seen
        java.util.Arrays.fill(last, -1);

        int left = 0, best = 0;
        for (int r = 0; r < nums.length; r++) {
            for (int p : primes) {
                if (nums[r] % p == 0) {
                    left = Math.max(left, last[p] + 1);  // shrink past the earlier element sharing p
                    last[p] = r;
                }
            }
            best = Math.max(best, r - left + 1);
        }
        return Math.max(best, 2);              // any pair is always valid
    }
}