class Solution {

    public int jump(int[] nums) {

        int s=0;
        int e =0;
        int maxIndex=0;
        int n = nums.length;
        int jumps=0;

        while(s<n-1){

            maxIndex = Math.max(maxIndex,s + nums[s]);

            if(s==e){
                jumps++;
                e = maxIndex;
            }
            if(e==n-1)return jumps;
            s++;
        }

        return jumps;
    }
}