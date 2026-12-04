class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashSet<String> seen = new HashSet<>();
        HashSet<String> duplicates = new HashSet<>();
        for (String s : arr) {
            if (!seen.add(s)) {
                duplicates.add(s);
            }
        }
        for (String s : arr) {
            if (!duplicates.contains(s)) {
                k--;
            }
            if (k == 0) {
                return s;
            }
        }
        return "";
    }
}
// class Solution {
//     public String kthDistinct(String[] arr, int k) {
//         int count = 0;
//         for (int i = 0; i < arr.length; i++) {
//             int freq = 0;
//             for (int j = 0; j < arr.length; j++) {
//                 if (arr[i].equals(arr[j])) {
//                     freq++;
//                 }
//             }
//             if (freq == 1) {
//                 count++;
//                 if (count == k) {
//                     return arr[i];
//                 }
//             }
//         }
//         return "";
//     }
// }
// class Solution {
//     public String kthDistinct(String[] arr, int k) {
//         HashMap <String , Integer> HS = new HashMap<>(); 
//         for (String s : arr){
//             HS.put(s, HS.getOrDefault(s,0)+1);
//         }   
//         for (String s :arr){
//             if (HS.get(s) == 1){
//                 k--; 
//                 if (k == 0){
//                     return s ; 
//                 }
//             }
//         }
//         return ""; 

//     }
// }