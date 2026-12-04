class Solution {
    public int countWords(String[] words1, String[] words2) {
        Map<String, Integer> map = new HashMap<>();
        for (String s : words1) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        for (String s : words2) {
            map.put(s, map.getOrDefault(s, 0) + 10);
        }
        int count = 0;
        for (String s : map.keySet()) {
            if (map.getOrDefault(s, 0) == 11) {
                count++;
            }
        }
        return count;
    }
}
// class Solution {
//     public int countWords(String[] words1, String[] words2) {
//         Map<String, Integer> map1 = new HashMap<>();
//         Map<String, Integer> map2 = new HashMap<>();
//         int count = 0;
//         for (String s : words1) {
//             map1.put(s, map1.getOrDefault(s, 0) + 1);
//         }
//         for (String s : words2) {
//             map2.put(s, map2.getOrDefault(s, 0) + 1);
//         }
//         for (String s : map1.keySet()) {
//             if (1 == map1.get(s) && map2.getOrDefault(s,0) == 1) {
//                 count++;
//             }
//         }
//         return count;
//     }
// }
// // class Solution {
// //     public int countWords(String[] words1, String[] words2) {
// //         int count = 0;
// //         for (int i = 0; i < words1.length; i++) {
// //             int freq_1 = 0;
// //             int freq_2 = 0;
// //             for (int j = 0; j < words1.length; j++) {
// //                 if (words1[i].equals(words1[j])) {
// //                     freq_1++;
// //                 }
// //             }
// //             for (int j = 0; j < words2.length; j++) {
// //                 if (words1[i].equals(words2[j])) {
// //                     freq_2++;
// //                 }
// //             }
// //             if (freq_1 == 1 && freq_2 == 1) {
// //                 count++;
// //             }
// //         }
// //         return count;
// //     }
// // }