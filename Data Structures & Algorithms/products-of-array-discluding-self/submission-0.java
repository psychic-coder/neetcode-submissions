class Solution {
    public int[] productExceptSelf(int[] nums) {
        int pro=1;
        int n=nums.length;
        int output[]= new int[n];
        int prefix=1;
        for(int i=0;i<nums.length;i++){
            output[i]=prefix;
            prefix*=nums[i];
        }
        int suffix=1;
        for(int i=nums.length-1;i>=0;i--){
            output[i]*=suffix;
            suffix*=nums[i];
        }
        return output;
    }
}  
