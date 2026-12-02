public class MinimumPartitioning {

    public static int findMinDiff(int arr[]) { // TC O(n*W)
        int n = arr.length;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        int W = sum / 2; // capacity
        int dp[][] = new int[n + 1][W + 1];
        for (int i = 0; i < W + 1; i++) {
            dp[0][i] = 0;
        }
        for (int i = 0; i < n + 1; i++) {
            dp[i][0] = 0;
        }
        for (int i = 1; i < n + 1; i++) {
            for (int j = 1; j < W + 1; j++) {
                if (arr[i - 1] <= j) {
                    int ans1 = arr[i - 1] + dp[i - 1][j - arr[i - 1]];
                    int ans2 = dp[i - 1][j];
                    dp[i][j] = Math.max(ans1, ans2);
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }
        int sum1 = dp[n][W];
        int sum2 = sum - sum1;
        int minDiff = Math.abs(sum1 - sum2);
        return minDiff;
    }

    public static void main(String args[]) {
        int arr[] = { 1, 6, 11, 5 };

        System.out.println(findMinDiff(arr));
    }
}
