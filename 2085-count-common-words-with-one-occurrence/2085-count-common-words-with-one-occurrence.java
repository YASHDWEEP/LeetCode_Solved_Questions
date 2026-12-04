class Solution {
    public int countWords(String[] words1, String[] words2) {
        int count = 0;
        for (int i = 0; i < words1.length; i++) {
            int freq_1 = 0;
            int freq_2 = 0;
            for (int j = 0; j < words1.length; j++) {
                if (words1[i].equals(words1[j])) {
                    freq_1++;
                }
            }
            for (int j = 0; j < words2.length; j++) {
                if (words1[i].equals(words2[j])) {
                    freq_2++;
                }
            }
            if (freq_1 == 1 && freq_2 == 1) {
                count++;
            }
        }
        return count;
    }
}