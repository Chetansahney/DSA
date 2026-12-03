class Solution {
    public int maximumDifference(int[] nums) {
        int ans = -1;
        int min = nums[0];

        for (int j = 1; j < nums.length; j++) {
            if (nums[j] > min) {
                ans = Math.max(ans, nums[j] - min);   // valid increasing pair
            } else {
                min = nums[j];                         // new smallest so far
            }
        }
        return ans;
    }
}