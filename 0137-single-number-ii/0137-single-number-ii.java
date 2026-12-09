class Solution {
    public int singleNumber(int[] nums) {
        HashMap<Integer, Integer> HS = new HashMap<>();
        for (int n : nums) {
            HS.put(n, HS.getOrDefault(n, 0) + 1);
        }
        for (int h : HS.keySet()) {
            if (HS.get(h) == 1) {
                return h;
            }
        }
        return -1;
    }
}