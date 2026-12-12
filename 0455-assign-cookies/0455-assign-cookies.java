class Solution {
    public int findContentChildren(int[] g, int[] s) {
        try {
            Thread thread1 = new Thread(() -> Arrays.sort(g));
            Thread thread2 = new Thread(() -> Arrays.sort(s));
            thread1.start();
            thread2.start();
            thread1.join();
            thread2.join();
        } catch (Exception e) {
        }

        int gIndex = g.length - 1;
        int sIndex = s.length - 1;

        if (sIndex < 0 || g[0] > s[sIndex]) {
            return 0;
        }

        if (s[0] > g[gIndex]) {
            return Math.min(sIndex + 1, gIndex + 1);
        }

        while (sIndex >= 0 && gIndex >= 0) {
            if (s[sIndex] >= g[gIndex]) {
                sIndex--;
                gIndex--;
            } else if (s[sIndex] < g[gIndex]) {
                int index = Arrays.binarySearch(g, s[sIndex]);
                if (index < 0) {
                    index = -index - 1;
                    index--;
                }
                gIndex = index;
            }
        }
        return s.length - sIndex - 1;
    }
}