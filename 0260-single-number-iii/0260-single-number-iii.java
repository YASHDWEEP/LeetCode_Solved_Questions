class Solution {
    public int[] singleNumber(int[] nums) {
        // HashMap<Integer, Integer> Hs = new HashMap<>();
        // for (int n : nums) {
        //     Hs.put(n, Hs.getOrDefault(n, 0) + 1);
        // }
        // for (int h : Hs.keySet()) {
        //     if (Hs.get(h) == 1) {
        //         arr[index++] = h;
        //     }
        // }
        // int[] arr = new int[2];
        // int index = 0;

        int first = 0;
        int second = 0;
        int XORSum = 0;
        for (int n : nums) {
            XORSum ^= n;
        }
        long diff = (long) XORSum & -(long) XORSum;

        for (int n : nums) {
            if (((long) n & diff) == 0) {
                first ^= n;
            } else {
                second ^= n;
            }
        }

        return new int[] { first, second };
    }
}