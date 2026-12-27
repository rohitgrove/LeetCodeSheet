public class MaximumReachableLevel {
    public static int maxLevel(int x, int fastRate, int slowRate, int t) {
        while (x < 100) {
            int requiredTime = (x < 70) ? fastRate : slowRate;

            if (t < requiredTime) {
                break;
            }

            t = t - requiredTime;
            x++;
        }

        return x;
    }

    public static void main(String[] args) {
        System.out.println(maxLevel(68, 2, 5, 9));
        System.out.println(maxLevel(70, 2, 5, 12));
        System.out.println(maxLevel(50, 2, 5, 5));
        System.out.println(maxLevel(99, 2, 5, 10));
    }
}
