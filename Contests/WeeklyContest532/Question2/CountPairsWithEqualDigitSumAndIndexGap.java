import java.util.HashMap;

public class CountPairsWithEqualDigitSumAndIndexGap {
    public static long countPairs(int[] nums, int d) {
        HashMap<Integer, Long> map = new HashMap<>();
        long count = 0;

        for (int j = 0; j < nums.length; j++) {
            if (j - d >= 0) {
                int sum = digitSum(nums[j - d]);

                map.put(sum, map.getOrDefault(sum, 0L) + 1);
            }

            int currentSum = digitSum(nums[j]);
            count += map.getOrDefault(currentSum, 0L);
        }

        return count;
    }

    public static int digitSum(int num) {
        int sum = 0;

        while (num > 0) {
            sum += num % 10;
            num = num / 10;
        }

        return sum;
    }

    public static void main(String[] args) {
        int[] nums1 = { 12, 21, 30, 3 };
        int d1 = 1;
        System.out.println(countPairs(nums1, d1));
        int[] nums2 = { 13, 23, 5, 31 };
        int d2 = 2;
        System.out.println(countPairs(nums2, d2));
    }
}
