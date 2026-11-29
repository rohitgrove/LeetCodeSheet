import java.util.HashSet;

public class FindTheMirrorException {
    public static int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        for (int num : nums) {
            int temp = num;
            int rev = 0;

            while (temp > 0) {
                int digit = temp % 10;
                rev = rev * 10 + digit;
                temp = temp / 10;
            }

            if (!set.contains(rev)) {
                return num;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] nums1 = { 19, 18, 18, 18, 91 };
        System.out.println(findMirrorException(nums1));
        int[] nums2 = { 7 };
        System.out.println(findMirrorException(nums2));
    }
}
