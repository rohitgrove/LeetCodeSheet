public class SmallestBalancedSplitQueries {
    public static int[] balancedSplits(String s, String[] queries) {
        int n = s.length();

        int[] prefix = new int[n];
        int[] suffix = new int[n];

        int mask = 0;

        for (int i = 0; i < n; i++) {
            mask |= (1 << (s.charAt(i) - 'a'));
            prefix[i] = mask;
        }
        mask = 0;

        for (int i = n - 1; i >= 0; i--) {
            mask |= (1 << (s.charAt(i) - 'a'));
            suffix[i] = mask;
        }

        int[] ans = new int[queries.length];

        for (int q = 0; q < queries.length; q++) {
            char l = queries[q].charAt(0);
            char r = queries[q].charAt(1);

            int rangeMask = 0;

            for (char ch = l; ch <= r; ch++) {
                rangeMask |= (1 << (ch - 'a'));
            }

            int low = 0;
            int high = n - 2;

            int result = -1;

            while (low <= high) {
                int mid = low + (high - low) / 2;

                int leftCount = Integer.bitCount(prefix[mid] & rangeMask);

                int rightCount = Integer.bitCount(suffix[mid + 1] & rangeMask);

                if (leftCount >= rightCount) {
                    if (leftCount == rightCount) {
                        result = mid;
                    }
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }

            ans[q] = result;
        }

        return ans;
    }

    public static void printArr(int ans[]) {
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        String s1 = "abcba";
        String[] queries1 = { "ac", "aa", "bb", "yz" };
        printArr(balancedSplits(s1, queries1));

        String s2 = "aabbc";
        String[] queries2 = { "ac", "ab", "cc", "dz" };
        printArr(balancedSplits(s2, queries2));

        String s3 = "ab";
        String[] queries3 = { "ab", "aa", "yz" };
        printArr(balancedSplits(s3, queries3));
    }
}