class Solution {
    public int minEatingSpeed(int[] piles, int h) {
          int low=1;
        int high=0;
       
        for(int arr:piles){
            high=Math.max(high,arr);
        }
        while(low<high){
            int mid = low+ ((high-low)/2);
             
            if (canFinish(piles, h, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    boolean canFinish(int[] piles,int h, int k){
        int totalHours=0;
        for(int pile:piles){
           totalHours += (int) Math.ceil((double) pile / k);
        }
        return totalHours<=h;
    }
}
