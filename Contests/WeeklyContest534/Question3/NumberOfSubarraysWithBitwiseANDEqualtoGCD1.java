import java.util.HashMap;
import java.util.Map;

public class NumberOfSubarraysWithBitwiseANDEqualtoGCD1 {
    public static long countSubarrays(int[] nums) {
        Map<Long, Long> prev = new HashMap<>();
        long ans = 0;

        for (int x : nums) {
            Map<Long, Long> curr = new HashMap<>();

            long key = encode(x, x);
            curr.put(key, 1L);

            for (Map.Entry<Long, Long> entry : prev.entrySet()) {

                long oldKey = entry.getKey();
                long count = entry.getValue();

                int oldAnd = (int) (oldKey >>> 32);
                int oldGcd = (int) oldKey;

                int newAnd = oldAnd & x;
                int newGcd = gcd(oldGcd, x);

                long newKey = encode(newAnd, newGcd);

                curr.put(newKey, curr.getOrDefault(newKey, 0L) + count);
            }

            for (Map.Entry<Long, Long> entry : curr.entrySet()) {
                long k = entry.getKey();

                int and = (int) (k >>> 32);
                int g = (int) k;

                if (and == g) {
                    ans += entry.getValue();
                }
            }

            prev = curr;
        }

        return ans;
    }

    public static long encode(int and, int g) {
        return ((long) and << 32) | (g & 0xffffffffL);
    }

    public static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    public static void main(String[] args) {
        int[] nums1 = { 2, 6, 3 };
        System.out.println(countSubarrays(nums1));

        int[] nums2 = { 1, 3, 7 };
        System.out.println(countSubarrays(nums2));

        int[] nums3 = { 4, 4, 4 };
        System.out.println(countSubarrays(nums3));

        int[] nums4 = { 2, 2, 2 };
        System.out.println(countSubarrays(nums4));
    }
}
