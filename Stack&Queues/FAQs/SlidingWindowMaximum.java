import java.util.PriorityQueue;

public class SlidingWindowMaximum {
    public static int[] maxSlidingWindow(int[] nums, int k) {
        int ans[] = new int[nums.length - k + 1];

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]);

        for (int i = 0; i < k; i++) {
            pq.offer(new int[] { nums[i], i });
        }

        ans[0] = pq.peek()[0];
        int idx = 1;
        for (int i = k; i < nums.length; i++) {
            pq.offer(new int[] { nums[i], i });

            while (!pq.isEmpty() && pq.peek()[1] <= (i - k)) {
                pq.poll();
            }

            ans[idx] = pq.peek()[0];
            idx++;
        }

        return ans;
    }

    public static void printArr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] nums = { 1, 3, -1, -3, 5, 3, 6, 7 };
        int k = 3;
        printArr(maxSlidingWindow(nums, k));
        int nums2[] = { 1, -1 };
        printArr(maxSlidingWindow(nums2, 1));
    }
}
