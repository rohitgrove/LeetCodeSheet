import java.util.Arrays;

public class MaximumBillBoardRevenueOptimizedApproach {
    public static long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {
        int n = positions.length;

        long leftMemo[] = new long[n + 1];
        long rightMemo[] = new long[n + 1];

        Arrays.fill(leftMemo, -1);
        Arrays.fill(rightMemo, -1);

        long ans = left(n, leftMemo, positions, gap, revenue);

        for (int i = 0; i < n; i++) {
            int l = upperBound(positions, (long) positions[i] - 2L * gap);
            int r = lowerBound(positions, (long) positions[i] + 2L * gap);
            long total = left(l, leftMemo, positions, gap, revenue) + (long) boost * revenue[i]
                    + right(r, n, rightMemo, positions, gap, revenue);
            ans = Math.max(ans, total);
        }

        return ans;
    }

    public static long left(int count, long leftMemo[], int positions[], int gap, int revenue[]) {
        if (count == 0) {
            return 0;
        }

        if (leftMemo[count] != -1) {
            return leftMemo[count];
        }

        int i = count - 1;
        int j = upperBound(positions, (long) positions[i] - gap);
        long skip = left(count - 1, leftMemo, positions, gap, revenue);
        long take = revenue[i] + left(j, leftMemo, positions, gap, revenue);

        return leftMemo[count] = Math.max(skip, take);
    }

    public static long right(int start, int n, long rightMemo[], int positions[], int gap, int revenue[]) {
        if (start == n) {
            return 0;
        }

        if (rightMemo[start] != -1) {
            return rightMemo[start];
        }

        int j = lowerBound(positions,
                (long) positions[start] + gap);
        long skip = right(start + 1, n, rightMemo, positions, gap, revenue);
        long take = revenue[start] + right(j, n, rightMemo, positions, gap, revenue);

        return rightMemo[start] = Math.max(skip, take);
    }

    public static int upperBound(int[] arr, long target) {
        int low = 0;
        int high = arr.length;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    public static int lowerBound(int[] arr, long target) {
        int low = 0;
        int high = arr.length;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }

    public static void main(String[] args) {
        int[] positions1 = { 1, 5, 9 };
        int[] revenue1 = { 2, 3, 4 };
        int gap1 = 4;
        int boost1 = 2;
        System.out.println(maxRevenue(positions1, revenue1, gap1, boost1));

        int[] positions2 = new int[] { 1, 3, 5 };
        int[] revenue2 = new int[] { 2, 6, 3 };
        int gap2 = 2;
        int boost2 = 2;
        System.out.println(maxRevenue(positions2, revenue2, gap2, boost2));
    }
}
