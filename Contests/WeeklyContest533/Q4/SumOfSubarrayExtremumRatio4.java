public class SumOfSubarrayExtremumRatio4 {
    public static long extremumRatioSum(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        int[] stack = new int[n];
        int top = -1;

        for (int i = 0; i < n; i++) {
            while (top >= 0 && nums[stack[top]] > nums[i]) {
                top--;
            }

            left[i] = (top == -1) ? -1 : stack[top];
            stack[++top] = i;
        }

        top = -1;

        for (int i = n - 1; i >= 0; i--) {
            while (top >= 0 && nums[stack[top]] > nums[i]) {
                top--;
            }

            right[i] = (top == -1) ? n : stack[top];
            stack[++top] = i;
        }

        SegmentTree seg = new SegmentTree(nums);

        int maxVal = 0;
        for (int x : nums) {
            maxVal = Math.max(maxVal, x);
        }

        long ans = 0;

        for (int i = 0; i < n; i++) {
            int m = nums[i];
            long total = (long) (i - left[i]) * (right[i] - i);
            ans += total;

            for (long t = 2L * m; t <= maxVal; t += m) {
                int target = (int) t;
                int p = seg.findLast(0, i - 1, target);
                int q = seg.findFirst(i + 1, n - 1, target);

                if (q == -1) {
                    q = n;
                }

                long leftCount = i - Math.max(left[i], p);
                long rightCount = Math.min(right[i], q) - i;
                long belowCount = leftCount * rightCount;
                ans += total - belowCount;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] nums1 = { 2, 5, 3 };
        int[] nums2 = { 2, 10 };
        int[] nums3 = { 1 };
        int[] nums4 = { 2, 1 };

        System.out.println(extremumRatioSum(nums1)); // 8
        System.out.println(extremumRatioSum(nums2)); // 7
        System.out.println(extremumRatioSum(nums3)); // 1
        System.out.println(extremumRatioSum(nums4)); // 4
    }
}
