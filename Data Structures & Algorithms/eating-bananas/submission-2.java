class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 0;
        int right = 0;
        for(int p: piles){
            right = Math.max(right, p);
        }
        while(left + 1 < right){
            int mid = left + (right- left) / 2;
            if(canFinish(mid, piles, h)){
                right = mid;
            }else{
                left = mid;
            }
        }
        return right;
    }

    private boolean canFinish(int mid, int[]piles, int h){
        int sum = piles.length;
        for(int pile: piles){
            sum +=(pile - 1) / mid;
            if(sum > h){
                return false;
            }
        }
        return true;
    }
}
