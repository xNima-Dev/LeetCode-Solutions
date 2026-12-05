class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        int maxReach = 0;

        for (int i = 0; i < n; i++) {
            // Current index is beyond the farthest index reachable so far
            if (i > maxReach) {
                return false;
            }

            maxReach = Math.max(maxReach, i + nums[i]);

            // Early exit once the last index is reachable
            if (maxReach >= n - 1) {
                return true;
            }
        }

        return true;
    }
}