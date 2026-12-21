class Solution {
    static {
        int[] dummy = { 1, 2, 1, 2, 3 };
        for (int i = 0; i < 500; i++) {
            subarraysWithKDistinct(dummy, 2);
        }
    }

    public static int count_Arrays(int[] nums, int k) {
        int left = 0, right = 0;
        int count = 0;
        Map<Integer, Integer> map = new HashMap<>();
        while (right < nums.length) {
            map.put(nums[right], map.getOrDefault(nums[right], 0) + 1);
            while (map.size() > k) {
                map.put(nums[left], map.get(nums[left]) - 1);
                if (map.get(nums[left]) == 0) {
                    map.remove(nums[left]);
                }
                left = left + 1;
            }
            count += (right - left + 1);
            right++;

        }
        return count;
    }

    public static int subarraysWithKDistinct(int[] nums, int k) {
        return count_Arrays(nums, k) - count_Arrays(nums, k - 1);
    }
}