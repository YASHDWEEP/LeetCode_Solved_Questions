class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        List<Integer> list = new ArrayList<>();

        for (int asteroid : asteroids) {

            boolean alive = true;

            while (alive && asteroid < 0 &&
                   !list.isEmpty() &&
                   list.get(list.size() - 1) > 0) {

                int top = list.get(list.size() - 1);

                if (top < Math.abs(asteroid)) {
                    list.remove(list.size() - 1);
                }
                else if (top == Math.abs(asteroid)) {
                    list.remove(list.size() - 1);
                    alive = false;
                }
                else {
                    alive = false;
                }
            }

            if (alive) {
                list.add(asteroid);
            }
        }

        return list.stream()
                   .mapToInt(Integer::intValue)
                   .toArray();
    }
}