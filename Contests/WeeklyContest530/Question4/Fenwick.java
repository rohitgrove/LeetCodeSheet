public class Fenwick {
    long[] tree;
    int n;

    public Fenwick(int n) {
        this.n = n;
        tree = new long[n + 1];
    }

    public void update(int i, long val) {
        i++;

        while (i <= n) {
            tree[i] += val;
            i += i & -i;
        }
    }

    public long query(int i) {
        long sum = 0;

        while (i > 0) {
            sum += tree[i];
            i -= i & -i;
        }

        return sum;
    }
}