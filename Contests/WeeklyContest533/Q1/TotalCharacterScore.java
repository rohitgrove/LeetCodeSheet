public class TotalCharacterScore {
    public static int calculateScore(String word, String chars, int[] limits) {
        int[] freq = new int[26];

        for (int i = 0; i < word.length(); i++) {
            freq[word.charAt(i) - 'a']++;
        }

        int score = 0;

        for (int i = 0; i < chars.length(); i++) {
            int index = chars.charAt(i) - 'a';
            score += Math.min(freq[index], limits[i]);
        }

        return score;
    }

    public static void main(String[] args) {
        String word1 = "aabbc";
        String chars1 = "abc";
        int[] limits1 = { 2, 1, 3 };
        System.out.println(calculateScore(word1, chars1, limits1));
        String word2 = "aba";
        String chars2 = "abc";
        int[] limits2 = { 1, 2, 5 };
        System.out.println(calculateScore(word2, chars2, limits2));
        String word3 = "leetcode";
        String chars3 = "etc";
        int[] limits3 = { 2, 1, 2 };
        System.out.println(calculateScore(word3, chars3, limits3));
    }
}
