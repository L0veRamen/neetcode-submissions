class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int[][] a = new int[position.length][2];
        for (int i = 0; i < position.length; i++) {
            a[i] = new int[] {position[i], speed[i]};
        }
        Arrays.sort(a, (p, q) -> q[0] - p[0]);
        
        double maxT = 0;
        int res = 0;
        for (int[] p : a) {
            double t = (double) (target - p[0]) / p[1];
            if (t > maxT) {
                maxT = t;
                res++;
            }
        }
        return res;
    }
}
