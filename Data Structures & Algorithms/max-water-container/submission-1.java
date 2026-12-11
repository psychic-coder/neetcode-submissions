class Solution {
    public int maxArea(int[] heights) {
       int max=0;
       int i=0;
       int j=heights.length-1;
       while(i<j){
        int loc=j-i;
        int currArea=Math.min(heights[i],heights[j])*loc;
        max=Math.max(currArea,max);
        if (heights[i] < heights[j]) {
                i++;
            } else {
                j--;
            }
       } 
       return max;
    }
}
