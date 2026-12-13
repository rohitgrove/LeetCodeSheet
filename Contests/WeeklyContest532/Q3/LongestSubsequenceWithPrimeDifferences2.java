import java.util.Arrays;

public class LongestSubsequenceWithPrimeDifferences2 {
    public static int longestGoodSubsequence(int[] nums) {
        int n = nums.length;

        int min = nums[0];
        int max = nums[0];

        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        }
        int maxDiff = max - min;
        boolean[] prime = new boolean[maxDiff + 1];
        Arrays.fill(prime, true);
        prime[0] = false;

        if (maxDiff >= 1) {
            prime[1] = false;
        }

        for (int i = 2; i * i <= maxDiff; i++) {
            if (prime[i]) {
                for (int j = i * i; j <= maxDiff; j += i) {
                    prime[j] = false;
                }
            }
        }

        int[][] dp = new int[n][n + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(0, -1, nums, dp, prime);
    }

    public static int solve(int i, int prev, int[] nums, int[][] dp, boolean[] prime) {
        if (i == nums.length) {
            return 0;
        }

        if (dp[i][prev + 1] != -1) {
            return dp[i][prev + 1];
        }

        int notTake = solve(i + 1, prev, nums, dp, prime);

        int take = 0;

        if (prev == -1 || prime[Math.abs(nums[i] - nums[prev])]) {
            take = 1 + solve(i + 1, i, nums, dp, prime);
        }

        return dp[i][prev + 1] = Math.max(take, notTake);
    }

    public static void main(String[] args) {
        int[] nums1 = { 1, 4, 6, 10 };
        System.out.println(longestGoodSubsequence(nums1));

        int[] nums2 = { 1, 4, 10, 9, 6 };
        System.out.println(longestGoodSubsequence(nums2));

        int[] nums3 = { 2, 5, 8, 11 };
        System.out.println(longestGoodSubsequence(nums3));
    }
}
