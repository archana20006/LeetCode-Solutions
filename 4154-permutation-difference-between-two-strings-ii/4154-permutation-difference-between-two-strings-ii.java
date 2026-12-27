class Solution {
    public long findPermutationDifference(String s, String t) {
        int n = s.length();
        int[][] posS = new int[26][];
        int[][] posT = new int[26][];
        int[] freq = new int[26];

        for (int i = 0; i < n; i++) {
            freq[s.charAt(i) - 'a']++;
        }

        for (int c = 0; c < 26; c++) {
            posS[c] = new int[freq[c]];
            posT[c] = new int[freq[c]];
            freq[c] = 0;
        }

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            posS[c][freq[c]++] = i;
        }

        for (int c = 0; c < 26; c++) {
            freq[c] = 0;
        }

        for (int i = 0; i < n; i++) {
            int c = t.charAt(i) - 'a';
            posT[c][freq[c]++] = i;
        }

        long total = 0;
        for (int c = 0; c < 26; c++) {
            for (int k = 0; k < posS[c].length; k++) {
                total += Math.abs(posS[c][k] - posT[c][k]);
            }
        }

        return total;
    }
}
