public class CountValidKDistanceStrings {
    public static int countValidStrings(int n, int k) {
        long mod = 1000000007;
        long ans = 1;

        for (int i = 0; i < k; i++) {
            ans = (ans * 26) % mod;
        }

        for (int i = 0; i < n - k; i++) {
            ans = (ans * 25) % mod;
        }

        return (int) ans;
    }

    public static void main(String[] args) {
        System.out.println(countValidStrings(3, 1));
        System.out.println(countValidStrings(3, 2));
    }
}
