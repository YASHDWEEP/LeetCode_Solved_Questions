class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq = new int[100];
        for (int i = 0; i < bulbs.size(); i++) {
            if (freq[bulbs.get(i) - 1] == 0) {
                freq[bulbs.get(i) - 1] = 1;
            } else {
                freq[bulbs.get(i) - 1] = 0;
            }
        }
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] == 1) {
                list.add(i + 1);
            }
        }
        return list;
    }
}