class Solution {
    public int[] singleNumber(int[] nums) {
        HashMap<Integer, Integer> Hs = new HashMap<>();
        for (int n : nums) {
            Hs.put(n, Hs.getOrDefault(n, 0) + 1);
        }
        int[] arr = new int[2];
        int index = 0;
        for (int h : Hs.keySet()) {
            if (Hs.get(h) == 1) {
                arr[index++] = h;
            }
        }
        return arr;
    }
}