public class MaximumBillBoardRevenueBruteForce {
    public static long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {
        int n = positions.length;

        long[] left = new long[n + 1];
        long[] right = new long[n + 1];

        for (int i = 0; i < n; i++) {
            int j = i - 1;

            while (j >= 0 && positions[i] - positions[j] < gap) {
                j--;
            }

            left[i + 1] = Math.max(left[i], revenue[i] + left[j + 1]);
        }

        for (int i = n - 1; i >= 0; i--) {
            int j = i + 1;

            while (j < n && positions[j] - positions[i] < gap) {
                j++;
            }

            right[i] = Math.max(right[i + 1], revenue[i] + right[j]);
        }

        long ans = left[n];

        for (int i = 0; i < n; i++) {
            int j = i - 1;

            while (j >= 0 && positions[i] - positions[j] < 2 * gap) {
                j--;
            }

            int k = i + 1;

            while (k < n && positions[k] - positions[i] < 2 * gap) {
                k++;
            }

            long total = left[j + 1] + (long) boost * revenue[i] + right[k];

            ans = Math.max(ans, total);
        }

        return ans;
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
