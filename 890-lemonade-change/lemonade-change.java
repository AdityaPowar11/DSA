class Solution {
    public boolean lemonadeChange(int[] bills) {


            int bills_5 =0;
            int bills_10 =0;

            for(int i =0;i<bills.length;i++){

                if(bills[i]==5)bills_5++;
                else if(bills[i]==10){
                    if(bills_5==0)return false;
                    else{
                        bills_5--;
                        bills_10++;
                    }
                }
                else{
                    if(bills_10>0 && bills_5 > 0){
                        bills_10--;
                        bills_5--;
                    }
                    else if(bills_5 >=3){
                        bills_5-=3;
                    }
                    else return false;
                }
            }

            return true;

    }
}