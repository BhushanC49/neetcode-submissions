class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int left = 1;
        int right = 0;
        int ans = Integer.MAX_VALUE;
        
        for(int i = 0; i < piles.length; i++){
            right = Math.max(right, piles[i]);
        }

        while(left <= right){

            int mid = left + (right - left) / 2;
            long totalHours = 0;

             for (int pile : piles) {
                totalHours += (int) Math.ceil((double) pile / mid);
            }

            if(totalHours <= h){
                ans = Math.min(ans, mid);
                right = mid - 1;
            }else{
                left = mid + 1;
            }
        }
        return ans;
    }
}
