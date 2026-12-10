class Solution {
    public int minBitFlips(int start, int goal) {
        int count = 0;
        int xor = start ^ goal;
        return Integer.bitCount(xor);
    }
}