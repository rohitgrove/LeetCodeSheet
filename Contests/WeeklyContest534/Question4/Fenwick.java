public class Fenwick {
    public int n;
    public long[] bit1, bit2;

    public Fenwick(int n) {
        this.n = n;
        bit1 = new long[n + 2];
        bit2 = new long[n + 2];
    }

    public void add(long[] bit, int i, long val) {
        while (i <= n) {
            bit[i] += val;
            i += i & -i;
        }
    }

    public long sum(long[] bit, int i) {
        long ans = 0;

        while (i > 0) {
            ans += bit[i];
            i -= i & -i;
        }

        return ans;
    }

    public void rangeAdd(int l, int r, long val) {
        int L = l + 1;
        int R = r + 1;

        add(bit1, L, val);
        add(bit1, R + 1, -val);

        add(bit2, L, val * (L - 1));
        add(bit2, R + 1, -val * R);
    }

    public long prefixSum(int i) {
        return sum(bit1, i) * i - sum(bit2, i);
    }

    public long querySuffix(int l) {
        return prefixSum(n) - prefixSum(l);
    }
}
