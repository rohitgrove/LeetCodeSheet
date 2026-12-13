public class LongestSubsequenceWithPrimeDifferences1 {
    public static int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
        int[][] memo;

        boolean[] prime;
        prime = new boolean[n];

        for (int i = 2; i < n; i++) {
            prime[i] = true;
        }

        for (int i = 2; i * i < n; i++) {
            if (prime[i]) {
                for (int j = i * i; j < n; j += i) {
                    prime[j] = false;
                }
            }
        }

        memo = new int[n][n + 1];

        for (int i = 0; i < n; i++) {
            java.util.Arrays.fill(memo[i], -1);
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, solve(i, -1, nums, memo, prime));
        }

        return ans;
    }

    public static int solve(int i, int prev, int[] nums, int[][] memo, boolean[] prime) {
        if (i == nums.length) {
            return 0;
        }
        int prevIndex = prev + 1;

        if (memo[i][prevIndex] != -1) {
            return memo[i][prevIndex];
        }
        int notTake = solve(i + 1, prev, nums, memo, prime);
        int take = 0;

        if (prev == -1 || prime[i - prev]) {
            take = 1 + solve(i + 1, i, nums, memo, prime);
        }

        return memo[i][prevIndex] = Math.max(take, notTake);
    }

    public static void main(String[] args) {
        int[] nums1 = { 5, 20, 11 };
        System.out.println(longestGoodSubsequence(nums1));
        int[] nums2 = { 12, 5, 10, 13, 15, 6 };
        System.out.println(longestGoodSubsequence(nums2));
    }
}
