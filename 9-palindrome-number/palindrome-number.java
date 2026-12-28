class Solution {
    public boolean isPalindrome(int x) {

        int s = x ;

        if(x<0)return false;
        int rev =0;

        while(s!=0){
            int l_d = s%10;
            rev = (rev*10) + l_d;
            s = s/10;
        }
        
        if(rev==x)return true;
        return false;

        
    }
}