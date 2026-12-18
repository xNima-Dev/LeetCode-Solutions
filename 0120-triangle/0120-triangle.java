import java.util.List;

class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[] dp = new int[n];

        // Initialize with the last row
        List<Integer> lastRow = triangle.get(n - 1);
        for (int i = 0; i < n; i++) {
            dp[i] = lastRow.get(i);
        }

        // Bottom-up DP from second-to-last row up to the top
        for (int r = n - 2; r >= 0; r--) {
            List<Integer> row = triangle.get(r);
            for (int c = 0; c <= r; c++) {
                dp[c] = row.get(c) + Math.min(dp[c], dp[c + 1]);
            }
        }

        return dp[0];
    }
}