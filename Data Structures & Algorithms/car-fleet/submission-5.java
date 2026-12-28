class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int[][]a = new int[position.length][2];
        for(int i = 0; i < position.length;i++){
            a[i] = new int[]{position[i], speed[i]};
        }
        Arrays.sort(a, (p,q) -> p[0] - q[0]);
        
        ArrayDeque<Double> st = new ArrayDeque<>();
        for(int[] p: a){
            double t = (double) (target - p[0]) / p[1];
            while(!st.isEmpty() && st.peek() <= t){
                st.pop();
            }
            st.push(t);
        }
        return st.size();
    }
}
