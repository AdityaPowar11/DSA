class Solution {
    public int[] productExceptSelf(int[] nums) {

        int[] ans = new int[nums.length];
        int prodr =1;
        int prodl =1;

        for(int i = nums.length-1;i>=0;i--){
            ans[i] = prodr;
            prodr = prodr * nums[i];
        }

        for(int i =0;i<nums.length;i++){
            ans[i] = ans[i] * prodl;
            prodl = nums[i]* prodl;
        }

        return ans;
        
    }
}