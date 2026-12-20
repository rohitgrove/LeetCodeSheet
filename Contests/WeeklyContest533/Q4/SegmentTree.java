public class SegmentTree {
    int n;
    int[] tree;

    public SegmentTree(int[] nums) {
        n = nums.length;
        tree = new int[4 * n];
        build(1, 0, n - 1, nums);
    }

    public void build(int node, int start, int end, int[] nums) {
        if (start == end) {
            tree[node] = nums[start];
            return;
        }

        int mid = (start + end) / 2;
        build(node * 2, start, mid, nums);
        build(node * 2 + 1, mid + 1, end, nums);

        tree[node] = Math.max(tree[node * 2], tree[node * 2 + 1]);
    }

    public int findLast(int ql, int qr, int target) {
        return findLast(1, 0, n - 1, ql, qr, target);
    }

    private int findLast(int node, int l, int r, int ql, int qr, int target) {

        if (r < ql || l > qr || tree[node] < target) {
            return -1;
        }

        if (l == r) {
            return l;
        }

        int mid = (l + r) / 2;

        int result = findLast(node * 2 + 1, mid + 1, r, ql, qr, target);

        if (result != -1) {
            return result;
        }

        return findLast(node * 2, l, mid, ql, qr, target);
    }

    public int findFirst(int ql, int qr, int target) {
        return findFirst(1, 0, n - 1, ql, qr, target);
    }

    private int findFirst(int node, int l, int r, int ql, int qr, int target) {
        if (r < ql || l > qr || tree[node] < target) {
            return -1;
        }

        if (l == r) {
            return l;
        }

        int mid = (l + r) / 2;

        int result = findFirst(node * 2, l, mid, ql, qr, target);

        if (result != -1) {
            return result;
        }

        return findFirst(node * 2 + 1, mid + 1, r, ql, qr, target);
    }
}