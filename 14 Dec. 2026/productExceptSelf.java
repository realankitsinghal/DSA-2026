class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefixM = new int[nums.length];
        int[] suffixM = new int[nums.length];
        int pc = 1;
        int sc = 1; 
        prefixM[0] = 1;
        suffixM[nums.length-1] = 1;
        //prefix count
        for(int i=1; i<nums.length; i++){
            prefixM[i]= pc*nums[i-1];
            pc=pc*nums[i-1];
        }
        //suffix count
        for(int i=nums.length-2; i>=0; i--){
            suffixM[i]= sc*nums[i+1];
            sc=sc*nums[i+1];
        }

        //product of array except self
        for(int i=0; i<nums.length; i++){
            nums[i] = prefixM[i]*suffixM[i];
        }
        return nums;
    }
}