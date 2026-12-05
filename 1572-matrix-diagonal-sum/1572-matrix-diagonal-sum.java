class Solution {
    public int diagonalSum(int[][] mat) {
        int n = mat.length;
        int ans = 0;

        // Primary diagonal
        for (int i = 0; i < n; i++) {
            ans = ans + mat[i][i];
        }

        // Secondary diagonal
        for (int i = 0; i < n; i++) {
            ans = ans + mat[i][n - 1 - i];
        }

        // Avoid counting the middle element twice
        if (n % 2 == 1) {
            ans -= mat[n / 2][n / 2];
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna