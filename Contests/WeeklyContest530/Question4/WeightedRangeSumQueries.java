import java.util.ArrayList;
import java.util.List;

public class WeightedRangeSumQueries {
    public static List<Long> rangeWeightedSum(int[] nums, int[][] queries) {
        int n = nums.length;
        Fenwick bit1 = new Fenwick(n);
        Fenwick bit2 = new Fenwick(n);

        for (int i = 0; i < n; i++) {
            bit1.update(i, nums[i]);
            bit2.update(i, (long) (i + 1) * nums[i]);
        }

        List<Long> ans = new ArrayList<>();

        for (int[] q : queries) {
            if (q[0] == 1) {
                int idx = q[1];
                int val = q[2];

                long diff = val - nums[idx];

                bit1.update(idx, diff);
                bit2.update(idx, diff * (idx + 1L));

                nums[idx] = val;
            }            else {
                int l = q[1];
                int r = q[2];
                long sum = bit1.query(r + 1)                         - bit1.query(l);
                long weighted = bit2.query(r + 1) - bit2.query(l);
                long result = weighted - (long) l * sum;
                ans.add(result);
            }
        }

        return ans;
    }
}
