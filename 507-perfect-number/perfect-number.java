class Solution {
    public boolean checkPerfectNumber(int num) {

        ArrayList<Integer> ans = new ArrayList<>();

        for(int i =1;i<num;i++){
            if(num%i==0){
                ans.add(i);
            }
        }
        int sum =0;
        for(int i :ans){
            sum += i;
        }

        return sum==num;
        
    }
}