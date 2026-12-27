import java.util.Arrays;

public class CountGoodArrays {
    static final int MOD = 1_000_000_007;

    public static int countGoodArrays(int[] nums) {
        int n = nums.length;
        int dp[][] = new int[n][101];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }

        return solve(nums, 0, 0, dp);
    }

    public static int solve(int nums[], int index, int prev, int dp[][]) {
        if (index == nums.length) {
            return 1;
        }

        if (dp[index][prev] != -1) {
            return dp[index][prev];
        }

        long ways = 0;

        int start;
        int end;

        if (index == 0) {
            start = 1;
            end = nums[index];
        } else {
            start = Math.max(1, prev - 1);
            end = Math.min(nums[index], prev + 1);
        }

        for (int v = start; v <= end; v++) {
            ways = (ways + solve(nums, index + 1, v, dp)) % MOD;
        }

        return dp[index][prev] = (int) ways;
    }

    public static void main(String[] args) {

        int[] nums1 = { 1, 100, 3 };
        int[] nums2 = { 100, 1, 2 };
        int[] nums3 = { 2, 100, 2 };

        System.out.println(countGoodArrays(nums1)); // 5
        System.out.println(countGoodArrays(nums2)); // 4
        System.out.println(countGoodArrays(nums3)); // 9
    }
}
