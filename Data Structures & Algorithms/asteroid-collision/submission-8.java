class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int[] st = new int[asteroids.length];
        int size = 0;
        for (int a : asteroids) {
            if (a > 0) {
                st[size++] = a;
                continue;
            }
            int x = -a;
            boolean alive = true;
            while (alive && size > 0 && st[size - 1] > 0) {
                int top = st[size - 1];
                if (top <= x)
                    size--;
                if (top >= x)
                    alive = false;
            }
            if (alive)
                st[size++] = a;
        }
        return Arrays.copyOf(st, size);
    }
}