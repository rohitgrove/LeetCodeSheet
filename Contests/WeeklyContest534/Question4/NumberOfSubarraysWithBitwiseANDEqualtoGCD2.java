import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NumberOfSubarraysWithBitwiseANDEqualtoGCD2 {
    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    public static long[] countSubarrays(int[] nums, int[][] queries) {
        int n = nums.length;
        int q = queries.length;

        long[] ans = new long[q];

        Integer[] order = new Integer[q];

        for (int i = 0; i < q; i++) {
            order[i] = i;
        }

        Arrays.sort(order, (a, b) -> Integer.compare(
                queries[a][1],
                queries[b][1]));

        Fenwick fw = new Fenwick(n);

        List<State> prev = new ArrayList<>();

        int queryIndex = 0;

        for (int r = 0; r < n; r++) {
            int x = nums[r];
            List<State> curr = new ArrayList<>();
            curr.add(new State(x, x, 1));

            for (State st : prev) {
                int newAnd = st.and & x;
                int newGcd = gcd(st.gcd, x);

                int size = curr.size();

                if (size > 0) {
                    State last = curr.get(size - 1);

                    if (last.and == newAnd && last.gcd == newGcd) {

                        last.count += st.count;

                    } else {
                        curr.add(new State(newAnd, newGcd, st.count));
                    }

                } else {
                    curr.add(new State(newAnd, newGcd, st.count));
                }
            }

            int used = 0;

            for (State st : curr) {
                int right = r - used;
                int left = right - st.count + 1;

                if (st.and == st.gcd) {
                    fw.rangeAdd(left, right, 1);
                }

                used += st.count;
            }

            while (queryIndex < q && queries[order[queryIndex]][1] == r) {
                int id = order[queryIndex];

                int l = queries[id][0];

                ans[id] = fw.querySuffix(l);

                queryIndex++;
            }

            prev = curr;
        }

        return ans;
    }

    public static void main(String[] args) {

        // Example 1
        int[] nums1 = { 2, 6, 3 };

        int[][] queries1 = {
                { 0, 2 },
                { 1, 2 },
                { 0, 1 }
        };

        System.out.println(
                Arrays.toString(countSubarrays(nums1, queries1)));

        // Output: [4, 2, 3]

        // Example 2
        int[] nums2 = { 1, 3, 7 };

        int[][] queries2 = {
                { 0, 2 },
                { 1, 2 }
        };

        System.out.println(
                Arrays.toString(countSubarrays(nums2, queries2)));

        // Output: [5, 2]

        // Example 3
        int[] nums3 = { 4, 4, 4 };

        int[][] queries3 = {
                { 0, 2 },
                { 1, 1 },
                { 1, 2 }
        };

        System.out.println(
                Arrays.toString(countSubarrays(nums3, queries3)));

        // Output: [6, 1, 3]
    }
}
