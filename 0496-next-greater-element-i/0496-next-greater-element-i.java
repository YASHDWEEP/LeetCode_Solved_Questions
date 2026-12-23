class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st = new Stack<>();
        Map<Integer, Integer> map = new HashMap<>();
        int j = nums2.length - 1;
        while (j >= 0) {
            while (!st.isEmpty() && st.peek() <= nums2[j]) {
                st.pop();
            }
            if (st.isEmpty()) {
                map.put(nums2[j], -1);
            } else {
                map.put(nums2[j], st.peek());
            }
            st.push(nums2[j]);
            j--;
        }
        int[] nge = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            nge[i] = map.get(nums1[i]);
        }
        return nge;
    }
}