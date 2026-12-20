public class SumOfSubarrayExtremumRatios3 {
    public static long extremumRatioSum(int[] nums) {
        long ans = 0;
        long count = 1;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                count++;
            } else {
                ans += count * (count + 1) / 2;
                count = 1;
            }
        }

        ans += count * (count + 1) / 2;

        return ans;
    }

    public static void main(String[] args) {
        int[] nums1 = { 2, 2, 5 };
        int[] nums2 = { 4, 8 };
        int[] nums3 = { 1 };
        int[] nums4 = { 3, 3, 3, 3 };

        System.out.println(extremumRatioSum(nums1)); // 4
        System.out.println(extremumRatioSum(nums2)); // 2
        System.out.println(extremumRatioSum(nums3)); // 1
        System.out.println(extremumRatioSum(nums4)); // 10
    }
}
