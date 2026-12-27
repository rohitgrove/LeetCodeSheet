public class PermutationDifferenceBetweenTwoStrings2 {
    public static long findPermutationDifference(String s, String t) {
        int n = s.length();
        int[] freq = new int[26];

        for (int i = 0; i < n; i++) {
            freq[t.charAt(i) - 'a']++;
        }

        int[][] positions = new int[26][];
        for (int i = 0; i < 26; i++) {
            positions[i] = new int[freq[i]];
        }

        int[] fill = new int[26];
        for (int i = 0; i < n; i++) {
            int ch = t.charAt(i) - 'a';

            positions[ch][fill[ch]++] = i;
        }

        int[] used = new int[26];
        long ans = 0;
        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';
            int j = positions[ch][used[ch]++];
            ans += Math.abs(i - j);
        }

        return ans;
    }

    public static void main(String[] args) {
        String s1 = "abc";
        String t1 = "bac";
        System.out.println(findPermutationDifference(s1, t1));

        String s2 = "aab";
        String t2 = "aba";
        System.out.println(findPermutationDifference(s2, t2));

        String s3 = "abba";
        String t3 = "baab";
        System.out.println(findPermutationDifference(s3, t3));

        String s4 = "aaaa";
        String t4 = "aaaa";
        System.out.println(findPermutationDifference(s4, t4));
    }
}
